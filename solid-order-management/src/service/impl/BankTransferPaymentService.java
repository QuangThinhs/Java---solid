package service.impl;

import service.PaymentService;

public class BankTransferPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Phuong thuc: Chuyen khoan -> Da nhan: " + amount + " VND");
    }
}