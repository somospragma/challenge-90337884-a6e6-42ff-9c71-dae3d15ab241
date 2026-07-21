package com.pragma.orders.application.service;

import com.pragma.orders.domain.model.Order;
import com.pragma.orders.domain.service.OrderService;
import com.pragma.orders.infrastructure.adapter.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderApplicationService implements OrderService {
    private final OrderRepository orderRepository;

    public OrderApplicationService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order registerOrder(Order order) {
        // Lógica para registrar el pedido y actualizar el inventario
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrderStatus(String orderId, OrderStatus newStatus) {
        // Lógica para actualizar el estado del pedido
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}