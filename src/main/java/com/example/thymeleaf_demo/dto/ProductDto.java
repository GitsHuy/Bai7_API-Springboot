package com.example.thymeleaf_demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Long productId;

    @NotEmpty(message = "Tên sản phẩm không được để trống")
    private String name;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "0.01", message = "Giá phải lớn hơn 0")
    private Double unitPrice;

    @NotNull(message = "Chiết khấu không được để trống")
    @DecimalMin(value = "0.00", message = "Chiết khấu không được âm")
    private Double discount;

    @NotEmpty(message = "Mô tả không được để trống")
    private String description;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải ít nhất là 1")
    private Integer quantity;

    @NotNull(message = "Trạng thái không được để trống")
    private Short status; // 1: Active, 0: Inactive

    private Date createDate;

    // Trường lưu Category ID (Quan trọng cho form)
    @NotNull(message = "Vui lòng chọn Danh mục")
    private Long categoryId; 
    
    // Trường lưu tên ảnh hiện tại (khi sửa)
    private String currentImages; 
    
    // Trường nhận file ảnh từ form (MultipartFile)
    private MultipartFile imageFile; 

    private Boolean isEdit = false;
}