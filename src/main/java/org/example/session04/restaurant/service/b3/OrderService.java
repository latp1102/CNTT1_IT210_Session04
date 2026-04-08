package org.example.session04.restaurant.service.b3;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public String getOrderDetail(Long id){
        return "thong tin don hang co id: " + id;
    }
}
