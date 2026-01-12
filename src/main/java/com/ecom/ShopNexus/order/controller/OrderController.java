package com.ecom.ShopNexus.order.controller;

import com.ecom.ShopNexus.order.dto.OrderResponse;
import com.ecom.ShopNexus.order.service.OrderService;
import com.ecom.ShopNexus.security.config.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder() {
        Long userId = SecurityUtil.getCurrentUserId();
        return ResponseEntity.ok(orderService.placeOrder(userId));
    }

    @GetMapping("/user")
    public ResponseEntity<List<OrderResponse>> getUserOrders() {
        Long userId = SecurityUtil.getCurrentUserId();
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }
}
