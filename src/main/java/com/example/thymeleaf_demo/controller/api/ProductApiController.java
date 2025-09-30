package com.example.thymeleaf_demo.controller.api;

import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.entity.Product;
import com.example.thymeleaf_demo.service.CategoryService;
import com.example.thymeleaf_demo.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@RestController 
@RequestMapping("/api/products") 
public class ProductApiController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService; 

    // 1. GET ALL
    @Operation(summary = "Lấy danh sách tất cả các Product")
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(products);
    }

    // 2. CREATE
    @Operation(
        summary = "Tạo mới một Product (Có xử lý File Ảnh)",
        requestBody = @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
    )
    @PostMapping
    public ResponseEntity<?> createProduct(
            @RequestParam("name") String name,
            @RequestParam("unitPrice") Double unitPrice,
            @RequestParam("discount") Double discount,
            @RequestParam("description") String description,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("status") Short status, 
            @RequestParam("categoryId") Long categoryId, 
            @Parameter(description = "File Ảnh Sản Phẩm", schema = @Schema(type = "string", format = "binary")) 
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        
        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Category ID " + categoryId + " not found.");
        }
        
        if (productService.findByName(name).isPresent()) {
             return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Product name '" + name + "' already exists.");
        }

        Product newProduct = new Product();
        newProduct.setName(name);
        newProduct.setUnitPrice(unitPrice);
        newProduct.setDiscount(discount);
        newProduct.setDescription(description);
        newProduct.setQuantity(quantity);
        newProduct.setStatus(status);
        newProduct.setCategory(optCategory.get()); 
        
        Product savedProduct = productService.save(newProduct, imageFile);
        
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // 3. UPDATE
    @Operation(
        summary = "Cập nhật Product theo ID (Có xử lý File Ảnh)",
        requestBody = @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestParam("name") String name,
            @RequestParam("unitPrice") Double unitPrice,
            @RequestParam("discount") Double discount,
            @RequestParam("description") String description,
            @RequestParam("quantity") Integer quantity,
            @RequestParam("status") Short status,
            @RequestParam("categoryId") Long categoryId,
            @Parameter(description = "File Ảnh Sản Phẩm mới", schema = @Schema(type = "string", format = "binary")) 
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        
        Optional<Product> optProduct = productService.findById(id);
        if (optProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product ID " + id + " not found.");
        }

        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("New Category ID " + categoryId + " not found.");
        }
        
        Product existingProduct = optProduct.get();
        existingProduct.setName(name);
        existingProduct.setUnitPrice(unitPrice);
        existingProduct.setDiscount(discount);
        existingProduct.setDescription(description);
        existingProduct.setQuantity(quantity);
        existingProduct.setStatus(status);
        existingProduct.setCategory(optCategory.get());
        
        Product updatedProduct = productService.save(existingProduct, imageFile);
        
        return ResponseEntity.ok(updatedProduct);
    }

    // 4. DELETE
    @Operation(summary = "Xóa Product theo ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        if (productService.findById(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product ID " + id + " not found.");
        }
        
        productService.deleteById(id);
        return ResponseEntity.ok().body("Product ID " + id + " deleted successfully.");
    }
}