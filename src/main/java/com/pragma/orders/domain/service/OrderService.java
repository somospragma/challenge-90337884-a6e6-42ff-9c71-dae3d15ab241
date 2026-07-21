package com.pragma.orders.domain.service;

import com.pragma.orders.domain.model.Order;

public interface OrderService {
    Order registerOrder(Order order);
    Order updateOrderStatus(String orderId, OrderStatus newStatus);
}