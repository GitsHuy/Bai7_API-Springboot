package com.example.thymeleaf_demo.service;

import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Path;

public interface IStorageService {
    // Khởi tạo thư mục lưu trữ
    void init();

    // Lưu file vào thư mục, trả về tên file đã đổi
    String store(MultipartFile file, String storedFilename);

    // Lấy tên file đã đổi dựa trên file gốc và UUID
    String getStorageFilename(MultipartFile file, String uuid);

    // Lấy đường dẫn (Path) của file
    Path load(String filename);

    // Xóa tất cả file
    void deleteAll();
}