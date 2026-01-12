package com.ecom.ShopNexus.cart.service;

import com.ecom.ShopNexus.cart.dto.CartSummaryResponse;
import com.ecom.ShopNexus.cart.entity.CartItem;
import com.ecom.ShopNexus.cart.repository.CartItemRepository;
import com.ecom.ShopNexus.common.exception.ResourceNotFoundException;
import com.ecom.ShopNexus.product.entity.Product;
import com.ecom.ShopNexus.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartRepository;
    private final ProductRepository productRepository;


    @Override
    public CartItem addToCart(CartItem item) {

         return cartRepository.save(item);
    }

    @Override
    public List<CartItem> getCart(Long userId) {
        return cartRepository.findByUserId(userId);
    }


    @Override
    public void removeItem(Long userId,Long itemId) {

        List<CartItem> cartItem=cartRepository.findByUserId(userId);
        cartRepository.deleteByUserIdAndId(userId,itemId);
    }

    @Override
    public CartSummaryResponse getSummary(Long userId) {

        List<CartItem> items=cartRepository.findByUserId(userId);

        BigDecimal totalAmount = BigDecimal.ZERO;
        int totalQuantity = 0;

        for (CartItem item : items) {

            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            totalAmount = totalAmount.add(
                    product.getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()))
            );

            totalQuantity += item.getQuantity();
        }

        return new CartSummaryResponse(totalQuantity,totalAmount);
    }

    @Override
    public List<CartItem> getAllCarts() {
        return cartRepository.findAll();
    }


}
