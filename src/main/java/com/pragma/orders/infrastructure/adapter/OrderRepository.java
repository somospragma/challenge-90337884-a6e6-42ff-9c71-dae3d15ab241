package com.pragma.orders.infrastructure.adapter;

import com.pragma.orders.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}