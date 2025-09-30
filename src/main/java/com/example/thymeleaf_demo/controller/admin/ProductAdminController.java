package com.example.thymeleaf_demo.controller.admin;

import com.example.thymeleaf_demo.dto.ProductDto;
import com.example.thymeleaf_demo.entity.Product;
import com.example.thymeleaf_demo.service.CategoryService;
import com.example.thymeleaf_demo.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/admin/products")
public class ProductAdminController {

    @Autowired
    private ProductService productService;
    
    @Autowired
    private CategoryService categoryService; 

    // 1. GET ALL & Search (List View)
    @GetMapping
    public String list(Model model, 
                       @PageableDefault(size = 5, sort = "productId", direction = Sort.Direction.DESC) Pageable pageable) {
        
        model.addAttribute("productsPage", productService.findAll(pageable));
        return "admin/products/list";
    }

    // 2. Add New Product (Show Form)
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("product", new ProductDto());
        // Truyền danh sách categories để hiển thị trong dropdown
        model.addAttribute("categories", categoryService.findAll()); 
        return "admin/products/addOrEdit";
    }

    // 3. Edit Product (Show Form with data)
    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Product> optProduct = productService.findById(id);
        
        if (optProduct.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sản phẩm!");
            return "redirect:/admin/products";
        }

        Product product = optProduct.get();
        ProductDto dto = new ProductDto();
        BeanUtils.copyProperties(product, dto);
        
        // Thiết lập các trường đặc biệt cho DTO
        dto.setIsEdit(true);
        dto.setCategoryId(product.getCategory().getCategoryId()); // Gán ID Category hiện tại
        dto.setCurrentImages(product.getImages()); // Gán tên file ảnh hiện tại

        model.addAttribute("product", dto);
        model.addAttribute("categories", categoryService.findAll()); 
        return "admin/products/addOrEdit";
    }

    // 4. Delete Product (SSR - Có thể giữ lại hoặc chuyển sang AJAX)
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa sản phẩm thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa sản phẩm. Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/products";
    }
    
    // ** LƯU Ý: Không có @PostMapping("/saveOrUpdate") vì đã dùng AJAX gọi API **
}