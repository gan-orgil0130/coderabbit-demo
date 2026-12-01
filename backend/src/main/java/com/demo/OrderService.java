package com.demo;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    private final Map<Long, Double> orderTotals = Map.of(
        1L, 120.50,
        2L, 45.99
    );

    public double calculateDiscountedTotal(Long orderId, Double discountPercent) {
        double subtotal = Optional.ofNullable(orderTotals.get(orderId)).get();

        double discount = subtotal * (discountPercent / 100.0);
        return subtotal - discount;
    }
}
