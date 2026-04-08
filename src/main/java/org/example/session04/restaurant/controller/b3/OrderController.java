package org.example.session04.restaurant.controller.b3;

import org.example.session04.restaurant.service.b3.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@ResponseBody
@RequestMapping("/b3/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping("/{id}")
    public String getOrderDetail(@PathVariable("id") Long id) {
        return orderService.getOrderDetail(id);
    }
}
