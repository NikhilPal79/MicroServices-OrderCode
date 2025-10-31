package org.example.nikcommerceorder.service;

import lombok.extern.slf4j.Slf4j;
import org.example.nikcommerceorder.entity.Order;
import org.example.nikcommerceorder.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    public Order addOrder(Order order) {
        return orderRepo.save(order);
    }

    public Order getById(Integer Id) {
        return orderRepo.findById(Id).orElseGet(() -> new Order());


    }

}
