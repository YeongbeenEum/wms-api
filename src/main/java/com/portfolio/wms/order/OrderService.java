package com.portfolio.wms.order;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository)
    {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<Order> findAll()
    {
        return orderRepository.findAll();
    }

    @Transactional
    public Order create(CreateOrderRequest request)
    {
        Order order = new Order(request.productName(), request.quantity());
        return orderRepository.save(order);
    }
}
