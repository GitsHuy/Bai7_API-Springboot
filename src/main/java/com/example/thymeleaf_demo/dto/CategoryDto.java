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
    // THAY ĐỔI: Thêm trường để lưu tên icon đã tồn tại (dùng cho form sửa)
    private String currentIcon; 

    // THAY ĐỔI: Thêm trường nhận file icon từ form/API
    private MultipartFile iconFile;
    private Boolean isEdit = false;
}

