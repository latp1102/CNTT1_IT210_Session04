package org.example.session04.restaurant.b1;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getAllOrders() {
        return "danh sach toan bo don hang";
    }
    public String getOrderById(Long id){
        return "thon tin don hang co id: " + id;
    }
}
