package com.example.shop.order.repository;


import com.example.shop.order.Order;

import java.util.List;

public interface OrderRepository {
    public Order findById(Long Id);
    public List<Order> findAll();
    public void save(Order order);
    public void deleteById(Long id);

}
