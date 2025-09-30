package com.example.thymeleaf_demo.service.impl;

import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.entity.Product;
import com.example.thymeleaf_demo.repository.ProductRepository;
import com.example.thymeleaf_demo.service.IStorageService;
import com.example.thymeleaf_demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    // Bổ sung các Service cần thiết
    @Autowired
    private IStorageService storageService; 
    
    // Lưu ý: Cần tiêm CategoryService nếu bạn muốn kiểm tra Category ID có tồn tại không
    // @Autowired 
    // private CategoryService categoryService; 

    @Override
    @Transactional
    public Product save(Product product, MultipartFile imageFile) {
        
        // --- Xử lý File Ảnh ---
        if (imageFile != null && !imageFile.isEmpty()) {
            UUID uuid = UUID.randomUUID();
            String storedFilename = storageService.getStorageFilename(imageFile, uuid.toString());
            
            // Lưu file vào đĩa và cập nhật tên file vào Entity
            storageService.store(imageFile, storedFilename);
            product.setImages(storedFilename);
        } else if (product.getProductId() != null) {
            // Trường hợp sửa: Giữ lại tên ảnh cũ nếu không có file mới
            Optional<Product> existingProduct = productRepository.findById(product.getProductId());
            existingProduct.ifPresent(p -> product.setImages(p.getImages()));
        }
        
        // Thiết lập ngày tạo/cập nhật (chỉ set khi tạo mới hoặc bạn muốn theo dõi)
        if (product.getProductId() == null) {
             product.setCreateDate(new Date()); 
        }
        
        return productRepository.save(product);
    }
    
    @Override
    public List<Product> findAll() {
        // Trả về tất cả Product, thường dùng cho API không phân trang
        return productRepository.findAll(); 
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
    
    // ... các phương thức khác ...
    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Optional<Product> findByName(String name) {
        return productRepository.findByName(name);
    }
}