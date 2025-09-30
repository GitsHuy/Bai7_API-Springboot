package com.example.thymeleaf_demo.controller.api;

import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.service.CategoryService;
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
@RequestMapping("/api/categories") 
public class CategoryApiController {

    @Autowired
    private CategoryService categoryService;

    // 1. GET ALL
    @Operation(summary = "Lấy danh sách tất cả các Category")
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }
        return ResponseEntity.ok(categories);
    }

    // 2. GET ONE
    @Operation(summary = "Lấy thông tin Category theo ID")
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Optional<Category> optCategory = categoryService.findById(id);
        return optCategory.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. CREATE
    @Operation(
        summary = "Tạo mới một Category (Có xử lý File Icon)",
        requestBody = @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE)) 
    )
    @PostMapping
    public ResponseEntity<?> createCategory(
            @RequestParam("categoryName") String categoryName,
            @Parameter(description = "File Icon/Ảnh đại diện", schema = @Schema(type = "string", format = "binary")) 
            @RequestParam(value = "icon", required = false) MultipartFile icon) {
        
        Category newCategory = new Category();
        newCategory.setName(categoryName);
        
        Category savedCategory = categoryService.save(newCategory, icon);
        
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    // 4. UPDATE
    @Operation(
        summary = "Cập nhật Category theo ID (Có xử lý File Icon)",
        requestBody = @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE))
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long id,
            @RequestParam("categoryName") String categoryName,
            @Parameter(description = "File Icon/Ảnh đại diện mới (Không bắt buộc)", schema = @Schema(type = "string", format = "binary")) 
            @RequestParam(value = "icon", required = false) MultipartFile icon) {
        
        Optional<Category> optCategory = categoryService.findById(id);
        if (optCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Category ID " + id + " not found.");
        }

        Category existingCategory = optCategory.get();
        existingCategory.setName(categoryName);
        existingCategory.setCategoryId(id); 
        
        Category updatedCategory = categoryService.save(existingCategory, icon);
        
        return ResponseEntity.ok(updatedCategory);
    }

    // 5. DELETE
    @Operation(summary = "Xóa Category theo ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        Optional<Category> optCategory = categoryService.findById(id);
        if (optCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Category ID " + id + " not found.");
        }
        
        // TODO: Kiểm tra nếu Category có Product liên quan
        
        categoryService.deleteById(id);
        return ResponseEntity.ok().body("Category ID " + id + " deleted successfully.");
    }
}