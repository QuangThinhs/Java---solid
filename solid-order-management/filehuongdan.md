# Bài tập tự luận Java Core Console: Áp dụng nguyên lý SOLID

# 1. Mục tiêu bài tập

Sinh viên cần xây dựng và chỉnh sửa một chương trình Java Core Console mô phỏng hệ thống quản lý đơn hàng đơn giản.

Thông qua bài tập, sinh viên phải áp dụng 5 nguyên lý SOLID:

- S: Single Responsibility Principle
- O: Open/Closed Principle
- L: Liskov Substitution Principle
- I: Interface Segregation Principle
- D: Dependency Inversion Principle

---

# 2. Ngữ cảnh bài toán

Một cửa hàng cần xây dựng hệ thống console để:

- Tạo đơn hàng
- Tính tổng tiền sản phẩm
- Tính phí vận chuyển
- Áp dụng giảm giá
- Thanh toán
- In hóa đơn
- Lưu đơn hàng

Ban đầu hệ thống được thiết kế chưa tốt: một class xử lý quá nhiều nhiệm vụ. Sinh viên cần refactor lại theo SOLID.

---

# 3. Cấu trúc source yêu cầu

```text
solid-order-management/
│
├── src/
│   ├── Main.java
│   │
│   ├── model/
│   │   ├── Product.java
│   │   ├── OrderItem.java
│   │   └── Order.java
│   │
│   ├── service/
│   │   ├── OrderCalculator.java
│   │   ├── DiscountService.java
│   │   ├── ShippingService.java
│   │   ├── PaymentService.java
│   │   ├── InvoicePrinter.java
│   │   └── OrderRepository.java
│   │
│   ├── service/impl/
│   │   ├── PercentageDiscountService.java
│   │   ├── FixedDiscountService.java
│   │   ├── StandardShippingService.java
│   │   ├── ExpressShippingService.java
│   │   ├── CashPaymentService.java
│   │   ├── BankTransferPaymentService.java
│   │   └── ConsoleInvoicePrinter.java
│   │
│   └── app/
│       └── OrderApplication.java
```

---

# 4. Yêu cầu triển khai từng bước

## Bước 1: Xây dựng các class model

### Product.java

```java
public class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public double getPrice() { return price; }
}
```
Tôi đề xuất sửa lại:
```java
class Product {
}
```


### OrderItem.java

```java
public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getSubTotal() {
        return product.getPrice() * quantity;
    }

    public Product getProduct() { return product; }

    public int getQuantity() { return quantity; }
}
```

### Order.java

```java
import java.util.ArrayList;
import java.util.List;

public class Order {

    private String orderId;
    private List<OrderItem> items = new ArrayList<>();

    public Order(String orderId) {
        this.orderId = orderId;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
```

---

# 5. Yêu cầu báo cáo

1. Giới thiệu bài toán
2. Phân tích code ban đầu
3. Các lỗi vi phạm SOLID
4. Thiết kế lại hệ thống
5. Giải thích từng nguyên lý SOLID đã áp dụng
6. Source code minh họa
7. Kết quả chạy chương trình
8. Kết luận

---

# 6. Tiêu chí chấm điểm

| Tiêu chí | Điểm |
|---|---|
| Phân tích đúng lỗi thiết kế ban đầu | 2 |
| Tách class đúng trách nhiệm SRP | 2 |
| Thiết kế interface hợp lý | 2 |
| Áp dụng OCP khi mở rộng chức năng | 1.5 |
| Áp dụng DIP trong OrderApplication | 1.5 |
| Code chạy được trên Java Core Console | 1 |

Tổng điểm: 10 điểm
