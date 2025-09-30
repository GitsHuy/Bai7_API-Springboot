package com.example.thymeleaf_demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(name = "product_name", length = 255, nullable = false, unique = true)
    private String name;

    @Column(length = 255)
    private String images; // Tên file ảnh (được lưu trong thư mục)

    @Column(nullable = false)
    private Double unitPrice;

    @Column(nullable = false)
    private Double discount; // Giá khuyến mãi

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Short status; // Ví dụ: 1-Active, 0-Inactive

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "create_date", nullable = false)
    private Date createDate;

    // --- Mối quan hệ Many-to-One với Category ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}