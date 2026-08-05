package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component("STUDENT")
public class StudentDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double originalPrice) {
        return originalPrice * 0.90; // ส่วนลด 10%
    }

    @Override
    public String getStrategyName() {
        return "STUDENT";
    }
}