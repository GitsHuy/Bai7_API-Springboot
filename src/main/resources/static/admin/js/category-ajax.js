$(document).ready(function () {
    const categoryForm = $('#categoryForm');
    const submitBtn = $('#submitBtn');

    // Bắt sự kiện submit của Form
    categoryForm.on('submit', function (e) {
        e.preventDefault(); // Ngăn chặn form submit theo cách truyền thống (SSR)
        
        // Vô hiệu hóa nút submit để tránh double click
        submitBtn.prop('disabled', true).text('Đang xử lý...');

        const categoryId = $('#categoryId').val();
        const isEdit = categoryId !== '';
        
        // 1. Tạo đối tượng FormData để gửi dữ liệu và File
        const formData = new FormData();
        
        // Lấy tên danh mục và thêm vào FormData
        const categoryName = $('#name').val(); 
        formData.append('categoryName', categoryName); 

        // Lấy file icon và thêm vào FormData
        const iconFile = $('#iconFile')[0].files[0];
        if (iconFile) {
            formData.append('icon', iconFile); 
        }

        // Nếu là Sửa, cần đảm bảo ID có trong URL (cho PUT)
        const url = isEdit 
            ? '/api/categories/' + categoryId // Endpoint cho PUT
            : '/api/categories';             // Endpoint cho POST
        
        const methodType = isEdit ? 'PUT' : 'POST';

        // 2. Gửi request AJAX
        $.ajax({
            url: url,
            type: methodType,
            data: formData,
            // Cài đặt cho việc gửi Form Data và File
            processData: false, 
            contentType: false, 
            
            success: function (response) {
                // Xử lý khi thành công
                const message = isEdit 
                    ? 'Cập nhật danh mục thành công! (API ID: ' + response.categoryId + ')'
                    : 'Thêm mới danh mục thành công! (API ID: ' + response.categoryId + ')';
                
                alert(message);
                
                // Chuyển hướng về trang danh sách (hoặc cập nhật bảng)
                window.location.href = '/admin/categories'; 
            },
            error: function (xhr, status, error) {
                // Xử lý khi có lỗi
                let errorMessage = 'Lỗi không xác định.';
                if (xhr.responseJSON && xhr.responseJSON.message) {
                    errorMessage = xhr.responseJSON.message;
                }
                alert('Thao tác thất bại: ' + errorMessage);
            },
            complete: function() {
                // Kích hoạt lại nút submit
                submitBtn.prop('disabled', false).text('Lưu');
            }
        });
    });
});