package com.ecom.ShopNexus.cart.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class CartSummaryResponse {
    private int totalItems;
    private BigDecimal totalAmount;
}
