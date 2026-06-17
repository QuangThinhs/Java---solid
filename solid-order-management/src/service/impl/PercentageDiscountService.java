package service.impl;

import service.DiscountService;

public class PercentageDiscountService implements DiscountService {
    private double percentage;

    public PercentageDiscountService(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * percentage;
    }
}