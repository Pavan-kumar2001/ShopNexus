package com.ecom.ShopNexus.cart.controller;


import com.ecom.ShopNexus.cart.dto.CartSummaryResponse;
import com.ecom.ShopNexus.cart.entity.CartItem;
import com.ecom.ShopNexus.cart.service.CartService;
import com.ecom.ShopNexus.security.config.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public CartItem addItemToCart(@RequestBody CartItem item) {
        return cartService.addToCart(item);
    }

    @GetMapping()
    public List<CartItem> getCart() {
     Long   userId=SecurityUtil.getCurrentUserId();
        return cartService.getCart(userId);
    }

    @GetMapping("/all")
    public List<CartItem> getCartAll() {
        return cartService.getAllCarts();
    }


    @GetMapping("/getSummary")
    public CartSummaryResponse getCartSummary() {
        Long userId=SecurityUtil.getCurrentUserId();
        return cartService.getSummary(userId);
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> remove(@PathVariable Long itemId) {
        Long userId = SecurityUtil.getCurrentUserId();
        cartService.removeItem(userId,itemId);
        return ResponseEntity.noContent().build();
    }
}
