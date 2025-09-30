package com.example.thymeleaf_demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "storage")
public class StorageProperties {
    /**
     * Folder location for storing files
     */
    private String location = "upload-dir"; // Tên thư mục lưu trữ mặc định

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}