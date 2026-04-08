package org.example.session04.restaurant.service.b5;

import org.example.session04.restaurant.b5.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public String getOrder(Long id){
        String order = orderRepository.findById(id);
        if(order==null){
            return "khong tim thay don hang";
        }
        return "don hang: "+order;
    }
    public String createOrder(Long id, String name){
        orderRepository.save(id, name);
        return "tạo don hang thanh công";
    }
    public String cancelOrder(Long id){
        orderRepository.delete(id);
        return "huy don hang thanh công";
    }
}
