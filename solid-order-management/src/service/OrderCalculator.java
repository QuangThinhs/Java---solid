package service;

import model.Order;
import model.OrderItem;

public class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;
        for (OrderItem item : order.getItems()) {
            total += item.getSubTotal();
        }
        return total;
    }
}