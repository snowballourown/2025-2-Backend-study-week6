package com.example.shop.order.service;

import com.example.shop.member.common.exception.BadRequestException;
import com.example.shop.member.common.message.ErrorMessage;
import com.example.shop.order.Order;
import com.example.shop.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderServiceImple implements OrderService {


    private final OrderRepository orderRepository;

    public Long createOrder(Order request) {
        Order existingOrder = orderRepository.findById(request.getId());

        if (existingOrder != null) {
            throw new BadRequestException(ErrorMessage.ORDER_NOT_FOUND);
        }

        Order order = new Order(
                request.getId());
        orderRepository.save(order);

        return order.getId();

    }


    @Transactional(readOnly = true)
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }



    @Transactional(readOnly = true)
    @Override
    public Order getOrderById(Long id) {
        Order order = orderRepository.findById(id);

        if (order == null) {
            throw new BadRequestException(ErrorMessage.ORDER_NOT_FOUND);
        }
        return order;
    }


    public void deleteOrder(Long id) {
        Order order =  orderRepository.findById(id);
        if (order == null) {
            throw new BadRequestException(ErrorMessage.ORDER_NOT_FOUND);
        }
        //repository를 통해 삭제
        orderRepository.deleteById(id);
    }
}
