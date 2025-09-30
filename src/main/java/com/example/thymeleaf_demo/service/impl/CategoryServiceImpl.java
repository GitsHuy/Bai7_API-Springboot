package com.example.thymeleaf_demo.service.impl;

import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.repository.CategoryRepository;
import com.example.thymeleaf_demo.service.CategoryService;
import com.example.thymeleaf_demo.service.IStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private IStorageService storageService; 

    @Override
    @Transactional
    public Category save(Category category, MultipartFile iconFile) {
        
        // --- LOGIC XỬ LÝ FILE ICON ---
        if (iconFile != null && !iconFile.isEmpty()) {
            UUID uuid = UUID.randomUUID();
            String storedFilename = storageService.getStorageFilename(iconFile, uuid.toString());
            
            storageService.store(iconFile, storedFilename);
            category.setIcon(storedFilename);
        } else if (category.getCategoryId() != null) {
            // Trường hợp sửa: Giữ lại tên icon cũ nếu không có file mới
            Optional<Category> existingCategory = categoryRepository.findById(category.getCategoryId());
            existingCategory.ifPresent(c -> {
                if (category.getIcon() == null) { 
                    category.setIcon(c.getIcon());
                }
            });
        }
        // --- KẾT THÚC LOGIC FILE ---

        return categoryRepository.save(category);
    }
    
    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll(); 
    }

    @Override
    public void deleteById(Long id) {
         categoryRepository.deleteById(id);
    }
    @Override
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }
    @Override
    public Page<Category> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }
    @Override
    public Page<Category> findByNameContaining(String name, Pageable pageable) {
        return categoryRepository.findByNameContaining(name, pageable);
    }
}