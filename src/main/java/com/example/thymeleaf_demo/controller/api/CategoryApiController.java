package com.example.thymeleaf_demo.controller.api;

import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Optional;
import io.swagger.v3.oas.annotations.Operation; // <-- Cần Import
import io.swagger.v3.oas.annotations.parameters.RequestBody; // <-- Cần Import
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.MediaType; // <-- Cần Import
import io.swagger.v3.oas.annotations.Parameter; // <-- Bổ sung import này

@RestController
@RequestMapping("/api/categories")
public class CategoryApiController {

	@Autowired
	private CategoryService categoryService;

	// 1. GET ALL
	@GetMapping
	public ResponseEntity<List<Category>> getAllCategories() {
		List<Category> categories = categoryService.findAll();
		return ResponseEntity.ok(categories);
	}

	// 2. GET ONE
	@GetMapping("/{id}")
	public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
		Optional<Category> optCategory = categoryService.findById(id);
		return optCategory.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

//    // 3. CREATE (Sử dụng @RequestParam cho dữ liệu Form-data)
//    @PostMapping
//    public ResponseEntity<?> createCategory(
//            @RequestParam("categoryName") String categoryName,
//            @RequestParam(value = "icon", required = false) MultipartFile icon) {
//        
//        Category newCategory = new Category();
//        newCategory.setName(categoryName);
//        
//        Category savedCategory = categoryService.save(newCategory, icon);
//        
//        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
//    }

	// 3. CREATE: Thêm mới Category (Sử dụng Annotation để Swagger nhận diện File)
	// URL: POST http://localhost:8088/api/categories
	// 3. CREATE: Thêm mới Category
	@Operation(
	    summary = "Tạo mới một Category (Có xử lý File Icon)",
	    requestBody = @RequestBody(content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE)) 
	)
	@PostMapping
	public ResponseEntity<?> createCategory(
	        @RequestParam("categoryName") String categoryName,
	        
	        // CẬP NHẬT: Thêm @Parameter để mô tả kiểu dữ liệu là FILE
	        @Parameter(description = "File Icon/Ảnh đại diện", schema = @Schema(type = "string", format = "binary")) 
	        @RequestParam(value = "icon", required = false) MultipartFile icon) { 
	    
	    Category newCategory = new Category();
	    newCategory.setName(categoryName);
	    
	    Category savedCategory = categoryService.save(newCategory, icon);
	    
	    return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
	}

	// 4. UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestParam("categoryName") String categoryName,
			@RequestParam(value = "icon", required = false) MultipartFile icon) {

		Optional<Category> optCategory = categoryService.findById(id);
		if (optCategory.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category ID " + id + " not found.");
		}

		Category existingCategory = optCategory.get();
		existingCategory.setName(categoryName);
		existingCategory.setCategoryId(id); // Đảm bảo ID được thiết lập lại

		Category updatedCategory = categoryService.save(existingCategory, icon);

		return ResponseEntity.ok(updatedCategory);
	}

	// 5. DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
		Optional<Category> optCategory = categoryService.findById(id);
		if (optCategory.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category ID " + id + " not found.");
		}

		// TODO: Logic kiểm tra Product liên quan nên được đặt ở đây hoặc trong Service

		categoryService.deleteById(id);
		return ResponseEntity.ok().body("Category ID " + id + " deleted successfully.");
	}
}