package com.example.thymeleaf_demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set; // Dùng Set để tránh lặp lại và dễ quản lý hơn

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    @Column(name = "category_name", length = 100, nullable = false)
    private String name;

    // BỔ SUNG: Trường lưu tên file icon/ảnh đại diện cho Category
    @Column(name = "icon", length = 255)
    private String icon; 

    // BỔ SUNG: Mối quan hệ One-to-Many với Product
    // mappedBy trỏ đến trường 'category' trong Entity Product
    // CascadeType.ALL: Cân nhắc nếu muốn xóa Category sẽ xóa Product liên quan (thường không nên dùng)
    // FetchType.LAZY: Tải Product khi cần (tối ưu hiệu năng)
    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<Product> products; 
}