package com.example.thymeleaf_demo.controller.admin;

import com.example.thymeleaf_demo.dto.CategoryDto;
import com.example.thymeleaf_demo.entity.Category;
import com.example.thymeleaf_demo.service.CategoryService;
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
@RequestMapping("/admin/categories")
public class CategoryAdminController {

    @Autowired
    private CategoryService categoryService;

    // 1. GET ALL & Search
    @GetMapping
    public String list(Model model, 
                       @PageableDefault(size = 5, sort = "categoryId", direction = Sort.Direction.DESC) Pageable pageable) {
        
        model.addAttribute("categoriesPage", categoryService.findAll(pageable));
        return "admin/categories/list";
    }

    // 2. Add New Category (Show Form)
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("category", new CategoryDto());
        return "admin/categories/addOrEdit";
    }

    // 3. Edit Category (Show Form with data)
    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Category> optCategory = categoryService.findById(id);
        
        if (optCategory.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy danh mục!");
            return "redirect:/admin/categories";
        }

        Category category = optCategory.get();
        CategoryDto dto = new CategoryDto();
        BeanUtils.copyProperties(category, dto);
        
        // Thiết lập các trường đặc biệt cho DTO
        dto.setIsEdit(true);
        dto.setCurrentIcon(category.getIcon()); // Gán tên icon hiện tại

        model.addAttribute("category", dto);
        return "admin/categories/addOrEdit";
    }
    
    // 4. Delete Category (Vẫn giữ SSR hoặc có thể chuyển sang AJAX)
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa danh mục thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa danh mục. Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }
    
    // ** LƯU Ý: @PostMapping("/saveOrUpdate") ĐÃ BỊ LOẠI BỎ (dùng AJAX) **
}