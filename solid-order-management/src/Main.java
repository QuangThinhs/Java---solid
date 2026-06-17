import app.OrderApplication;
import model.Order;
import model.OrderItem;
import model.Product;
import service.OrderCalculator;
import service.OrderRepository;
import service.impl.*;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo một vài sản phẩm mẫu
        Product p1 = new Product("P01", "Chuot May Tinh", 250000);
        Product p2 = new Product("P02", "Ban Phim Co", 750000);
        Product p3 = new Product("P03", "Tai Nghe Gaming", 500000);

        // 2. Tạo đơn hàng và thêm sản phẩm vào đơn
        Order order = new Order("DH-2026-001");
        order.addItem(new OrderItem(p1, 2)); // 2 chuột = 500k
        order.addItem(new OrderItem(p2, 1)); // 1 bàn phím = 750k
        order.addItem(new OrderItem(p3, 1)); // 1 tai nghe = 500k
        // Tổng tiền gốc ban đầu: 1 triệu 750k

        // 3. Ráp các dịch vụ vào App (Dependency Injection)
        // Bạn có thể tự do thay đổi loại dịch vụ ở đây (VD: hoán đổi giữa các loại ship, loại giảm giá)
        OrderApplication app = new OrderApplication(
            new OrderCalculator(),
            new PercentageDiscountService(0.1), // Áp dụng giảm giá 10%
            new ExpressShippingService(),       // Sử dụng Ship hỏa tốc (50k)
            new BankTransferPaymentService(),   // Chọn thanh toán Chuyển khoản ngân hàng
            new ConsoleInvoicePrinter(),
            new OrderRepository()
        );

        // 4. Bắt đầu xử lý đơn hàng
        app.processOrder(order);
    }
}