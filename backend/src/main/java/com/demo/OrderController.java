package com.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}/total")
    public double getOrderTotal(
            @PathVariable Long id,
            @RequestParam(required = false) Double discountPercent) {
        return orderService.calculateDiscountedTotal(id, discountPercent);
    }
}
