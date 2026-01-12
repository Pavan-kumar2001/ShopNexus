package com.ecom.ShopNexus.cart.service;

import com.ecom.ShopNexus.cart.dto.CartSummaryResponse;
import com.ecom.ShopNexus.cart.entity.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(CartItem item);
    List<CartItem> getCart(Long userId);
    void removeItem(Long userId,Long itemId);

    CartSummaryResponse getSummary(Long userId);

    List<CartItem> getAllCarts();
}
