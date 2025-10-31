package org.example.nikcommerceorder.controller;

import org.example.nikcommerceorder.entity.Order;
import org.example.nikcommerceorder.repo.OrderRepo;
import org.example.nikcommerceorder.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping()
    public Order addOrder(@RequestBody Order order) {
        return orderService.addOrder(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable("id") Integer id) {
        return orderService.getById(id);
    }
}
