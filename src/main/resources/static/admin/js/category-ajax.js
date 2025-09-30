// Đặt trong src/main/resources/static/admin/js/category-ajax.js

$(document).ready(function () {
    const categoryForm = $('#categoryForm');
    const submitBtn = $('#submitBtn');

    // Bắt sự kiện submit của Form
    categoryForm.on('submit', function (e) {
        e.preventDefault(); 
        
        submitBtn.prop('disabled', true).text('Đang xử lý...');

        const categoryId = $('#categoryId').val();
        const isEdit = categoryId !== '';
        
        console.log("AJAX submission initiated. Is Edit: " + isEdit);

        // 1. Tạo đối tượng FormData để gửi dữ liệu và File
        const formData = new FormData();
        
        // Lấy tên danh mục
        const categoryName = $('#name').val(); 
        formData.append('categoryName', categoryName); // Tên field phải khớp với @RequestParam trong API

        // Lấy file icon
        const iconFile = $('#iconFile')[0].files[0];
        if (iconFile) {
            formData.append('icon', iconFile); // Tên field 'icon' phải khớp với @RequestParam trong API
        }

        // Định nghĩa URL và Method
        const url = isEdit 
            ? '/api/categories/' + categoryId // PUT cho Sửa
            : '/api/categories';             // POST cho Thêm mới
        
        const methodType = isEdit ? 'PUT' : 'POST';

        // 2. Gửi request AJAX
        $.ajax({
            url: url,
            type: methodType,
            data: formData,
            processData: false, 
            contentType: false, 
            
            success: function (response) {
                const message = isEdit 
                    ? `Cập nhật thành công Category ID: ${response.categoryId}`
                    : `Thêm mới thành công Category ID: ${response.categoryId}`;
                
                alert(message);
                
                // Chuyển hướng về trang danh sách
                window.location.href = '/admin/categories'; 
            },
            error: function (xhr) {
                let errorMessage = 'Lỗi không xác định.';
                if (xhr.responseJSON && xhr.responseJSON.message) {
                    errorMessage = xhr.responseJSON.message;
                } else if (xhr.status === 400 && xhr.responseText) {
                    errorMessage = "Lỗi dữ liệu: " + xhr.responseText.substring(0, 100) + '...'; 
                }
                alert('Thao tác thất bại. Chi tiết: ' + errorMessage);
                console.error("AJAX Error:", xhr);
            },
            complete: function() {
                submitBtn.prop('disabled', false).text('Lưu (AJAX)');
            }
        });
    });
});