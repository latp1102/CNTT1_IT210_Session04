package org.example.session04.restaurant.controller.b1;

import org.example.session04.restaurant.service.b1.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller("legacyController")
@ResponseBody
@RequestMapping("/b1/orders")
public class LegacyController {
    private final OrderService orderService;
    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping
    public String getAllOrders() {
        return orderService.getAllOrders();
    }
    @GetMapping("/{id}")
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}
