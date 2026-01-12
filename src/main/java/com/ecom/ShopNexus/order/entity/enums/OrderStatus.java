package com.ecom.ShopNexus.order.entity.enums;

public enum OrderStatus {
    CREATED,        // order created from cart
    PAYMENT_PENDING,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
