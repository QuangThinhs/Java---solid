package service;

import model.Order;

public interface InvoicePrinter {
    void printInvoice(Order order, double total, double discount, double shipping, double finalAmount);
}