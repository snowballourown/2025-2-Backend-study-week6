package com.example.shop.order.service;

import com.example.shop.order.Order;

import java.util.List;

public interface OrderService {
    public Long createOrder(Order request);
    public List<Order> getAllOrders();
    public void deleteOrder(Long id);

    public Order getOrderById(Long id);
}
