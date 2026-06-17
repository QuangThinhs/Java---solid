package service.impl;

import model.Order;
import model.OrderItem;
import service.InvoicePrinter;

public class ConsoleInvoicePrinter implements InvoicePrinter {
    @Override
    public void printInvoice(Order order, double total, double discount, double shipping, double finalAmount) {
        System.out.println("\n==========================================");
        System.out.println("             HOA DON DON HANG             ");
        System.out.println("Ma don hang: " + order.getOrderId());
        System.out.println("------------------------------------------");
        for (OrderItem item : order.getItems()) {
            System.out.printf("- %-18s x%-2d : %,10.0f VND\n", 
                item.getProduct().getName(), 
                item.getQuantity(), 
                item.getSubTotal());
        }
        System.out.println("------------------------------------------");
        System.out.printf("Tong tien san pham : %,10.0f VND\n", total);
        System.out.printf("Giam gia           : -%,9.0f VND\n", discount);
        System.out.printf("Phi van chuyen     : +%,9.0f VND\n", shipping);
        System.out.println("------------------------------------------");
        System.out.printf("TONG THANH TOAN    : %,10.0f VND\n", finalAmount);
        System.out.println("==========================================\n");
    }
}