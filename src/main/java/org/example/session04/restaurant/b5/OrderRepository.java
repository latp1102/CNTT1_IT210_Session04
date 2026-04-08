package org.example.session04.restaurant.b5;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class OrderRepository {
    private final Map<Long, String> orders = new HashMap<>();
    public String findById(Long id) {
        return orders.get(id);
    }
    public void save(Long id, String name){
        orders.put(id, name);
    }
    public void delete(Long id){
        orders.remove(id);
    }
}
