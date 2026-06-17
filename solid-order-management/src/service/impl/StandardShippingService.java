package service.impl;

import model.Order;
import service.ShippingService;

public class StandardShippingService implements ShippingService {
    @Override
    public double calculateShippingFee(Order order) {
        return 20000; // Phí ship tiêu chuẩn 20k
    }
}