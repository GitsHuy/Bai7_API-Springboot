package com.example.thymeleaf_demo.service;

import com.example.thymeleaf_demo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import java.util.Optional;
import java.util.List;

public interface ProductService {
    Product save(Product product, MultipartFile imageFile);
    void deleteById(Long id);
    Optional<Product> findById(Long id);
    List<Product> findAll(); 
    Page<Product> findAll(Pageable pageable);
    Optional<Product> findByName(String name);
}