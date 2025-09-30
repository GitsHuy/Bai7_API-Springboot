$(document).ready(function () {
    const productForm = $('#productForm');
    const submitBtn = $('#submitBtn');

    productForm.on('submit', function (e) {
        e.preventDefault(); 
        
        submitBtn.prop('disabled', true).text('Đang xử lý...');

        const productId = $('#productId').val();
        const isEdit = productId !== '';
        
        console.log("Product AJAX submission initiated. Is Edit: " + isEdit);

        // 1. Tạo đối tượng FormData
        const formData = new FormData();
        
        // Thu thập tất cả các trường dữ liệu
        formData.append('name', $('#name').val()); 
        formData.append('unitPrice', $('#unitPrice').val()); 
        formData.append('discount', $('#discount').val()); 
        formData.append('description', $('#description').val()); 
        formData.append('quantity', $('#quantity').val()); 
        formData.append('status', $('#status').val()); 
        formData.append('categoryId', $('#categoryId').val()); 

        // Thu thập File Ảnh
        const imageFile = $('#imageFile')[0].files[0];
        if (imageFile) {
            formData.append('imageFile', imageFile); // Tên field phải khớp với @RequestParam trong API
        }

        // Định nghĩa URL và Method
        const url = isEdit 
            ? '/api/products/' + productId // PUT cho Sửa
            : '/api/products';             // POST cho Thêm mới
        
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
                    ? `Cập nhật thành công Product ID: ${response.productId}`
                    : `Thêm mới thành công Product ID: ${response.productId}`;
                
                alert(message);
                
                // Chuyển hướng về trang danh sách
                window.location.href = '/admin/products'; 
            },
            error: function (xhr) {
                let errorMessage = 'Lỗi không xác định.';
                if (xhr.responseJSON) {
                    // Nếu API trả về JSON (ví dụ: lỗi validation)
                    errorMessage = xhr.responseJSON.message || JSON.stringify(xhr.responseJSON);
                } else if (xhr.responseText) {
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