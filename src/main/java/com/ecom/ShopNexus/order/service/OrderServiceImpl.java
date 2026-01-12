package com.ecom.ShopNexus.order.service;

import com.ecom.ShopNexus.cart.entity.CartItem;
import com.ecom.ShopNexus.cart.repository.CartItemRepository;
import com.ecom.ShopNexus.common.exception.ResourceNotFoundException;
import com.ecom.ShopNexus.order.dto.OrderItemResponse;
import com.ecom.ShopNexus.order.dto.OrderResponse;
import com.ecom.ShopNexus.order.entity.Order;
import com.ecom.ShopNexus.order.entity.OrderItem;
import com.ecom.ShopNexus.order.entity.enums.OrderStatus;
import com.ecom.ShopNexus.order.repository.OrderItemRepository;
import com.ecom.ShopNexus.order.repository.OrderRepository;
import com.ecom.ShopNexus.product.entity.Product;
import com.ecom.ShopNexus.product.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderResponse placeOrder(Long userId) {

        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        if (cartItems.isEmpty()) {
            throw new ResourceNotFoundException("Cart is empty");
        }

        Order order = Order.builder()
                .userId(userId)
                .status(OrderStatus.PAID)
                .createdAt(LocalDateTime.now())
                .build();

        orderRepository.save(order);

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(cartItem.getProductId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Product not found"));

            if (product.getStock() < cartItem.getQuantity()) {
                throw new ResourceNotFoundException(
                        "Insufficient stock for product " + product.getName());
            }

            product.setStock(product.getStock() - cartItem.getQuantity());

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .productId(product.getId())
                    .quantity(cartItem.getQuantity())
                    .price(product.getPrice())
                    .build();

            orderItemRepository.save(orderItem);

            totalAmount = totalAmount.add(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(cartItem.getQuantity())
                    )
            );
        }

        order.setTotalAmount(totalAmount);

        cartItemRepository.deleteByUserId(userId);

        return mapToResponse(order);
    }


    @Override
    public List<OrderResponse> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order) {

        List<OrderItemResponse> items =
                orderItemRepository.findByOrder(order)
                        .stream()

                        .map(i -> OrderItemResponse.builder()
                                .productId(i.getProductId())
                                .quantity(i.getQuantity())
                                .price(i.getPrice())
                                .build())
                        .toList();

        return OrderResponse.builder()
                .orderId(order.getId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .items(items)
                .build();
    }
}
