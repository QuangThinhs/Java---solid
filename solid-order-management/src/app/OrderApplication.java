package app;

import model.Order;
import service.*;

public class OrderApplication {
    private OrderCalculator calculator;
    private DiscountService discountService;
    private ShippingService shippingService;
    private PaymentService paymentService;
    private InvoicePrinter invoicePrinter;
    private OrderRepository repository;

    public OrderApplication(OrderCalculator calculator, DiscountService discountService,
                            ShippingService shippingService, PaymentService paymentService,
                            InvoicePrinter invoicePrinter, OrderRepository repository) {
        this.calculator = calculator;
        this.discountService = discountService;
        this.shippingService = shippingService;
        this.paymentService = paymentService;
        this.invoicePrinter = invoicePrinter;
        this.repository = repository;
    }

    public void processOrder(Order order) {
        double total = calculator.calculateTotal(order);
        double discount = discountService.applyDiscount(total);
        double shipping = shippingService.calculateShippingFee(order);
        double finalAmount = total - discount + shipping;

        // Thực hiện chuỗi hành động theo đúng quy trình bài toán đề ra
        invoicePrinter.printInvoice(order, total, discount, shipping, finalAmount);
        paymentService.pay(finalAmount);
        repository.save(order);
    }
}