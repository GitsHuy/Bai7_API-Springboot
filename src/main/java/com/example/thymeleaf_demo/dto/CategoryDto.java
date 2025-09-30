package com.example.thymeleaf_demo.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {
    private Long categoryId;

    @NotEmpty(message = "Tên danh mục không được để trống")
    @Length(min = 3, message = "Tên danh mục phải có ít nhất 3 ký tự")
    private String name;
    
    // Trường lưu tên icon đã tồn tại (Được set từ Entity khi Sửa)
    private String currentIcon; 

    // Trường nhận file icon từ form/API (Không cần nữa vì dùng FormData)
    // private MultipartFile iconFile; 
    
    private Boolean isEdit = false;
}