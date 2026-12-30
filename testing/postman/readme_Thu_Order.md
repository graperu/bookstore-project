# Thu_Order – Postman Collection (Thư)

**Phạm vi API:** Order, VAT Invoice (repo `graperu/bookstore-project`, backend `http://localhost:8081`).

## 1. Hướng dẫn chạy

1. Clone repository và chạy Backend, Frontend theo README.
2. Khởi động cơ sở dữ liệu SQL Server.
3. Import Collection `Thu_Order.postman_collection.json` vào Postman.
4. Tạo Environment `BookStore Local` với các biến:

| Variable | Giá trị |
|---|---|
| baseUrl | http://localhost:8081 |
| userToken | JWT User |
| adminToken | JWT Admin |
| orderId | ID đơn hàng |

5. Đăng nhập để lấy Token và tạo đơn hàng để lấy `orderId`.
6. Chạy các API theo thứ tự trong Collection.

## 2. Nội dung kiểm thử

- **Order:** Lấy danh sách đơn hàng, tạo đơn hàng, xem chi tiết, cập nhật phương thức thanh toán, cập nhật giao hàng, hủy đơn, xác nhận nhận hàng, trả hàng, duyệt/từ chối trả hàng và xóa đơn hàng.
- **VAT Invoice:** Lấy thông tin và lưu hóa đơn VAT.
- **Kiểm thử lỗi:** Thiếu dữ liệu, ID không tồn tại, không có Token, sai quyền và trạng thái đơn hàng không hợp lệ.

## 3. Phạm vi và lưu ý

- Mỗi endpoint có ít nhất một trường hợp kiểm thử thành công.
- Các API chính có thêm trường hợp kiểm thử thất bại.
- Sử dụng JWT Bearer Token để xác thực.
- `userToken` và `adminToken` phải tương ứng với đúng quyền người dùng.
- `orderId` được lấy từ Response khi tạo đơn hàng thành công.
- Một số API phụ thuộc trạng thái đơn hàng. Ví dụ: chỉ xác nhận nhận hàng khi đơn đã giao và chỉ hủy khi người bán chưa xác nhận giao hàng.
- Nên sử dụng các đơn hàng riêng cho từng trường hợp kiểm thử để tránh xung đột trạng thái.

## 4. Kết quả chạy thực tế (Postman)

**Môi trường:** Spring Boot, SQL Server, Postman, Backend `http://localhost:8081`.

| API | HTTP Status | Kết quả |
|---|---|---|
| Login User | 200 OK | PASS |
| Create Order | 200 OK | PASS (4/4 assertions) |
| Update Payment Method | 500 | Lỗi trạng thái đơn hàng |
| Update Shipping | 403 | Access Denied |
| Cancel Order | 500 | Đơn hàng không đủ điều kiện hủy |
| Confirm Received | 500 | Đơn hàng chưa được giao |

**Đánh giá:**
- Đăng nhập và tạo đơn hàng hoạt động thành công.
- Các API còn lại cần tiếp tục kiểm thử với dữ liệu và trạng thái phù hợp.
- Cần kiểm tra lại phân quyền đối với API Update Shipping.
- Các API VAT Invoice và những API chưa chạy cần bổ sung kết quả thực tế sau khi kiểm thử.

## 5. Kết luận

Collection `Order` hỗ trợ kiểm thử các chức năng quản lý đơn hàng và hóa đơn VAT của hệ thống BookStore. Kết quả ban đầu xác nhận chức năng đăng nhập và tạo đơn hàng hoạt động tốt. Một số API còn gặp vấn đề về trạng thái nghiệp vụ và phân quyền, cần tiếp tục kiểm tra và hoàn thiện.