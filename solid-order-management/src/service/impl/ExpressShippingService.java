package service.impl;

import model.Order;
import service.ShippingService;

public class ExpressShippingService implements ShippingService {
    @Override
    public double calculateShippingFee(Order order) {
        return 50000; // Phí ship hỏa tốc 50k
    }
}