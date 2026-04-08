package org.example.session04.restaurant.service.b1;

import org.example.session04.restaurant.b1.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    @Autowired
    public void setOrderRepository(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }
    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }
}
