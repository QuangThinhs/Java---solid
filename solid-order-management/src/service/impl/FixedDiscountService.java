package service.impl;

import service.DiscountService;

public class FixedDiscountService implements DiscountService {
    private double fixedAmount;

    public FixedDiscountService(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return Math.min(totalAmount, fixedAmount);
    }
}