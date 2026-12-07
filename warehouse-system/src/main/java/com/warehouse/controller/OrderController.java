package com.warehouse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.entity.Order;
import com.warehouse.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order create(@RequestBody OrderService.OrderInput input) {
        return orderService.createOrder(input);
    }

    @GetMapping
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    @PostMapping("/add-to-priority-tree")
    public Order addToTree(@RequestParam Long orderId) {
        return orderService.addOrderToTree(orderId);
    }

    @GetMapping("/priority/inorder")
    public List<Order> inorder() {
        return orderService.getInorder();
    }

    @GetMapping("/priority/highest")
    public Order highest() {
        return orderService.getHighest();
    }

    @GetMapping("/priority/lowest")
    public Order lowest() {
        return orderService.getLowest();
    }
}