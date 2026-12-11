package com.example.ecommerce.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.service.OrderService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController 
@RequestMapping("/order")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> listAllOrders() {
        return orderService.listOrders();
    }
    
    @GetMapping("/{id}")
    public Order findOneOrder(@PathVariable Long id) {
        return orderService.findOrder(id).orElseThrow(() -> 
            new RuntimeException("Order not found"));
    }

    @PostMapping
    public Order Create(@RequestBody Order entity) {
        return orderService.createOrder(entity);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Order updateOrder(@RequestBody Order entity, @PathVariable Long id) {
        return orderService.updateTotalOrder(entity, id);
    }

    @PatchMapping("/{id}/pay")
    public Order payOrder(@PathVariable Long id){
        return orderService.orderPaid(id);
    }

    @PatchExchange("/{id}/cancel")
    public Order cancelOrder(@PathVariable Long id){
        return orderService.orderCancel(id);
    }
    
}
