package com.example.demo.strategy;

import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class DiscountContext {

    private final Map<String, DiscountStrategy> strategies;

    // Spring จะทำ Auto-injection ทุก Implementations ของ DiscountStrategy เข้ามาใน Map ตามชื่อ Bean
    public DiscountContext(Map<String, DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public double getFinalPrice(String discountType, double originalPrice) {
        DiscountStrategy strategy = strategies.getOrDefault(discountType, strategies.get("NONE"));
        return strategy.calculateDiscountedPrice(originalPrice);
    }
}