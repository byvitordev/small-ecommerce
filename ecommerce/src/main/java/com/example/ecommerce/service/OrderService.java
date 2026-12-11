package com.example.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.Status;
import com.example.ecommerce.repository.OrderRepository;

@Service 
public class OrderService {
    
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public List<Order> listOrders(){
        return orderRepository.findAll();
    }

    public Optional<Order> findOrder(Long id){
        return orderRepository.findById(id);
    }

    public Order createOrder(Order entity){
        entity.setStatus(Status.PENDING);
        return orderRepository.save(entity);
    }

    public void deleteOrder(Long id){
        if(!orderRepository.existsById(id)){
            throw new RuntimeException("Order not found");
        }

        orderRepository.deleteById(id);
    }

    public Order updateTotalOrder(Order updateOrder, Long id){

        Order order = orderRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Order not found"));

        order.setTotal(updateOrder.getTotal());

        return orderRepository.save(order);
    }

    public Order orderPaid(Long id) {

        Order order = orderRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Order not found"));

        if (order.getStatus() != Status.PENDING) {
            throw new IllegalStateException(
                "Only pending orders can be paid");
        }

        order.setStatus(Status.PAID);

        return orderRepository.save(order);
    }

    public Order orderCancel(Long id) {

        Order order = orderRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Order not found"));

        if (order.getStatus() == Status.CANCELLED) {
            throw new IllegalStateException(
                "Order is already canceled");
        }

        if (order.getStatus() != Status.PENDING) {
            throw new IllegalStateException(
                "Only pending orders can be canceled");
        }

        order.setStatus(Status.CANCELLED);

        return orderRepository.save(order);
    }

    
}

