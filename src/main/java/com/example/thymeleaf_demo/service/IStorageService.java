package com.example.thymeleaf_demo.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.stream.Stream;

public interface IStorageService {
    void init();
    String getStorageFilename(MultipartFile file, String id);
    void store(MultipartFile file, String storedFilename);
    Stream<Path> loadAll();
    Path load(String filename);
    Resource loadAsResource(String filename);
    void delete(String storedFilename);
}