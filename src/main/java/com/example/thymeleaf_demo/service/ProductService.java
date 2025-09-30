package com.example.thymeleaf_demo.service;

import com.example.thymeleaf_demo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import java.util.Optional;
import java.util.List; // Bổ sung để lấy danh sách đầy đủ cho API

public interface ProductService {
    
    // Phương thức lưu/cập nhật Product, cần MultipartFile cho ảnh
    Product save(Product product, MultipartFile imageFile);
    
    void deleteById(Long id);
    Optional<Product> findById(Long id);
    
    // Sử dụng List để trả về tất cả Product cho API GET /api/products
    List<Product> findAll(); 
    
    // Sử dụng Page để trả về danh sách có phân trang (dùng cho Controller SSR nếu cần)
    Page<Product> findAll(Pageable pageable);
    
    Optional<Product> findByName(String name);
}