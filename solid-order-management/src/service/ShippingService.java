package service;

import model.Order;

public interface ShippingService {
    double calculateShippingFee(Order order);
}