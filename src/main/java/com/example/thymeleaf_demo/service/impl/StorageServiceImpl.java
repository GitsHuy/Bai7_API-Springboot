package com.example.thymeleaf_demo.service.impl;

import com.example.thymeleaf_demo.config.StorageProperties;
import com.example.thymeleaf_demo.service.IStorageService;
import org.apache.commons.io.FilenameUtils;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

@Service
public class StorageServiceImpl implements IStorageService {

    private final Path rootLocation;

    public StorageServiceImpl(StorageProperties properties) {
        // Khởi tạo thư mục lưu trữ
        this.rootLocation = Paths.get(properties.getLocation());
    }

    @Override
    @PostConstruct // Hàm này được chạy sau khi bean được khởi tạo
    public void init() {
        try {
            Files.createDirectories(rootLocation);
            System.out.println("Storage folder initialized at: " + rootLocation.toAbsolutePath());
        } catch (IOException e) {
            // Log lỗi nếu không tạo được thư mục
            throw new RuntimeException("Could not initialize storage", e);
        }
    }

    @Override
    public String store(MultipartFile file, String storedFilename) {
        try {
            if (file.isEmpty()) {
                throw new RuntimeException("Failed to store empty file.");
            }
            Path destinationFile = this.rootLocation.resolve(Paths.get(storedFilename)).normalize().toAbsolutePath();
            
            // Kiểm tra xem file có bị lưu ra ngoài thư mục gốc không
            if (!destinationFile.getParent().equals(this.rootLocation.toAbsolutePath())) {
                throw new RuntimeException("Cannot store file outside current directory.");
            }
            
            // Sao chép file
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            }
            return storedFilename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file.", e);
        }
    }

    @Override
    public String getStorageFilename(MultipartFile file, String uuid) {
        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        return uuid + "." + extension;
    }

    // Các hàm load, deleteAll có thể được implement sau nếu cần thiết
    @Override
    public Path load(String filename) {
        return rootLocation.resolve(filename);
    }
    
    @Override
    public void deleteAll() {
        // Không implement ở đây vì thường không dùng trong thực tế
    }
}