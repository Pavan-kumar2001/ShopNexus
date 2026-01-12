package com.ecom.ShopNexus.order.repository;

import com.ecom.ShopNexus.order.entity.Order;
import com.ecom.ShopNexus.order.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrder(Order order);
}
