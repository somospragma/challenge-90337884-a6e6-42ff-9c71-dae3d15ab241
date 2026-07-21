package com.pragma.orders.domain.model;

import java.util.List;

public class Order {
    private String id;
    private List<Product> products;
    private OrderStatus status;

    public Order(String id, List<Product> products, OrderStatus status) {
        this.id = id;
        this.products = products;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public OrderStatus getStatus() {
        return status;
    }
}

class Product {
    private String name;
    private int quantity;

    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }
}

enum OrderStatus {
    PENDING, PROCESSED, SENT, DELIVERED
}