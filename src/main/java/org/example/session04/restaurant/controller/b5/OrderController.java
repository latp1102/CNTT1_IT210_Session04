package org.example.session04.restaurant.controller.b5;

import org.example.session04.restaurant.service.b5.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@ResponseBody
@RequestMapping("/b5/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping("/{id}")
    public String getAllOrders(@PathVariable("id") Long id) {
        return orderService.getOrder(id);
    }
    @PostMapping
    public String createOrder(@RequestParam("id") Long id, @RequestParam String name) {
        return orderService.createOrder(id, name);
    }
    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable("id") Long id) {
        return orderService.cancelOrder(id);
    }
}
