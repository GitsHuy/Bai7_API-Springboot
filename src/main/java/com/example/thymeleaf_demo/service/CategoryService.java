package com.example.thymeleaf_demo.service;

import com.example.thymeleaf_demo.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile; // <-- Cần thiết
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    
    // Đã thay đổi để nhận thêm MultipartFile cho icon
    Category save(Category category, MultipartFile iconFile); 
    
    void deleteById(Long id);
    Optional<Category> findById(Long id);
    Page<Category> findAll(Pageable pageable);
    // Bổ sung để phục vụ API GET ALL không phân trang
    List<Category> findAll(); 
    Page<Category> findByNameContaining(String name, Pageable pageable);
}