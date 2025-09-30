package com.example.thymeleaf_demo.repository;

import com.example.thymeleaf_demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Thêm hàm tìm kiếm Product theo tên
    Optional<Product> findByName(String name);

    // Thêm hàm tìm kiếm Product theo tên (chứa một phần) để phục vụ chức năng tìm kiếm
    // List<Product> findByNameContaining(String name); 
}