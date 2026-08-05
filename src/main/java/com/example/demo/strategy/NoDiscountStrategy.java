package com.example.demo.strategy;

import org.springframework.stereotype.Component;

@Component("NONE")
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscountedPrice(double originalPrice) {
        return originalPrice;
    }

    @Override
    public String getStrategyName() {
        return "NONE";
    }
}