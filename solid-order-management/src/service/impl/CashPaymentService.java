package service.impl;

import service.PaymentService;

public class CashPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Phuong thuc: Tien mat -> Đa thu: " + amount + " VND");
    }
}