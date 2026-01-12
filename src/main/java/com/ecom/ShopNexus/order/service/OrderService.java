package com.ecom.ShopNexus.order.service;

import com.ecom.ShopNexus.order.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(Long userId);

    List<OrderResponse> getOrdersByUser(Long userId);

    OrderResponse getOrderById(Long orderId);
}
