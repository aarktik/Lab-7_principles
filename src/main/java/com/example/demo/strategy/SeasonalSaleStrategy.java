package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component("SEASONAL")
public class SeasonalSaleStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double originalPrice) {
        return originalPrice * 0.80; // ส่วนลด 20%
    }

    @Override
    public String getStrategyName() {
        return "SEASONAL";
    }
}