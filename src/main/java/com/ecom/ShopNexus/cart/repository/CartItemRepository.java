package com.ecom.ShopNexus.cart.repository;

import com.ecom.ShopNexus.cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(Long userId);

    void deleteByUserId(Long userId,Long prodId);

    void deleteByUserId(Long userId);

    void deleteByUserIdAndId(Long userId,Long prodId);
}
