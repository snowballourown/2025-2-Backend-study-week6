package com.example.shop.order.repository;


import com.example.shop.order.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepositoryImple implements OrderRepository{
    @PersistenceContext
    private EntityManager em;


    //개별 주문 정보 상세 조회
    @Override
    public Order findById(Long Id) {
        return em.find(Order.class, Id);
    }

    //주문목록 조회
    @Override
    public List<Order> findAll() {
        return em.createQuery("SELECT m FROM Order m ", Order.class)
                .getResultList();
    }

    @Override
    public void save(Order order) {
        em.persist(order);
    }

    @Override
    public void deleteById(Long id) {
        Order order = em.find(Order.class, id);
        em.remove(order);

    }


}
