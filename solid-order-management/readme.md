BÁO CÁO BÀI TẬP: ÁP DỤNG NGUYÊN LÝ SOLID TRONG HỆ THỐNG QUẢN LÝ ĐƠN HÀNG

## 1. Giới thiệu bài toán
Bài tập yêu cầu xây dựng một ứng dụng Java Core Console mô phỏng hệ thống quản lý đơn hàng cho một cửa hàng. Các chức năng chính bao gồm:
* Tạo và quản lý thông tin đơn hàng, sản phẩm.
* Tính tổng tiền sản phẩm trong đơn hàng.
* Tính phí vận chuyển (gồm nhiều hình thức: Tiêu chuẩn, Hỏa tốc).
* Áp dụng chương trình giảm giá (gồm nhiều loại: Giảm theo %, Giảm số tiền cố định).
* Thực hiện thanh toán (Tiền mặt, Chuyển khoản ngân hàng).
* In hóa đơn ra màn hình Console.
* Lưu thông tin đơn hàng vào cơ sở dữ liệu (giả lập).

## 2. Phân tích code ban đầu & Các lỗi vi phạm SOLID
Thiết kế ban đầu dồn toàn bộ các xử lý (từ tính toán, vận chuyển, giảm giá, thanh toán, in ấn đến lưu trữ) vào chung một class hoặc liên kết trực tiếp các class cụ thể với nhau. Thiết kế này vi phạm nghiêm trọng các nguyên lý SOLID:

* **Vi phạm SRP (Single Responsibility Principle):** Class `Order` hoặc một class chính vừa phải lưu trữ dữ liệu, vừa tự tính tổng tiền, tự tính phí ship, tự in hóa đơn và tự lưu vào DB. Khi một trong các logic này thay đổi (ví dụ: thay đổi cách trình bày hóa đơn), ta phải sửa lại chính class đó, dễ làm ảnh hưởng đến các logic tính toán khác.
* **Vi phạm OCP (Open/Closed Principle):** Khi cửa hàng muốn thêm một phương thức giảm giá mới hoặc cổng thanh toán mới (ví dụ: Ví điện tử), ta bắt buộc phải vào code cũ để sửa đổi, thêm các câu lệnh rẽ nhánh `if-else` hoặc `switch-case`. Việc này làm tăng rủi ro gây lỗi cho hệ thống hiện tại.
* **Vi phạm LSP (Liskov Substitution Principle):** Do không sử dụng tính đa hình thông qua Interface/Abstract class, các lớp xử lý cụ thể bị ràng buộc chặt chẽ, không thể thay thế linh hoạt cho nhau khi chạy chương trình.
* **Vi phạm ISP (Interface Segregation Principle):** Nếu gộp chung tất cả hành động vào một Interface lớn (ví dụ: `IOrderProcessor` chứa cả `pay()`, `print()`, `save()`), các class triển khai sẽ bị ép buộc phải implement cả những hàm mà chúng không thực sự cần đến.
* **Vi phạm DIP (Dependency Inversion Principle):** Lớp ứng dụng cấp cao (`OrderApplication`) gọi trực tiếp các lớp cấp thấp thông qua từ khóa `new` (ví dụ: `CashPaymentService payment = new CashPaymentService()`). Điều này làm cho ứng dụng bị phụ thuộc hoàn toàn vào các cài đặt cụ thể, cực kỳ khó bảo trì và kiểm thử.

---

## 3. Thiết kế lại hệ thống theo SOLID
Hệ thống đã được tái cấu trúc (Refactor) tách thành 5 tầng package rõ ràng để đảm bảo tính độc lập và phân tách trách nhiệm:

```text
solid-order-management/
└── src/
    ├── Main.java
    ├── app/
    │   └── OrderApplication.java (Bộ điều hướng, áp dụng DIP)
    ├── model/
    │   ├── Product.java       (Chỉ lưu dữ liệu sản phẩm)
    │   ├── OrderItem.java     (Chỉ lưu sản phẩm và số lượng)
    │   └── Order.java         (Chỉ lưu danh sách các mặt hàng)
    ├── service/
    │   ├── DiscountService.java (Interface giảm giá)
    │   ├── ShippingService.java (Interface vận chuyển)
    │   ├── PaymentService.java  (Interface thanh toán)
    │   ├── InvoicePrinter.java  (Interface in hóa đơn)
    │   ├── OrderCalculator.java (Class tính tổng tiền)
    │   └── OrderRepository.java (Class lưu trữ dữ liệu)
    └── service/impl/
        ├── PercentageDiscountService.java
        ├── FixedDiscountService.java
        ├── StandardShippingService.java
        ├── ExpressShippingService.java
        ├── CashPaymentService.java
        ├── BankTransferPaymentService.java
        └── ConsoleInvoicePrinter.java