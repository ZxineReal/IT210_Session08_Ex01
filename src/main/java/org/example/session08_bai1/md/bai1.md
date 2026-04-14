## 1. Lọt khoảng trắng vào Database
Annotation @NotNull chỉ kiểm tra giá trị khác null. 
Khi người dùng nhập chuỗi chỉ chứa khoảng trắng (ví dụ: "   "), 
giá trị vẫn là một String hợp lệ (không null). 
Do đó validation pass, dữ liệu được lưu vào DB, bưu tá nhận nhãn dán trống.

## 2. Không chặn được request từ Postman gây lỗi 500
Method updateAddress thiếu annotation @Valid trước @RequestBody.
Bean Validation không được kích hoạt.
Request invalid vẫn đi vào body method,
logic lưu database bị crash (NullPointerException hoặc constraint violation), 
server trả về 500 Internal Server Error thay vì trả lỗi validation chuẩn (400 Bad Request).