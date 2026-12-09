package com.example.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.model.OrderItem;
import com.example.ecommerce.repository.OrderItemRepository;

@Service
public class OrderItemService {
    
    private final OrderItemRepository orderitemRepository;

    public OrderItemService(OrderItemRepository orderitemRepository){
        this.orderitemRepository = orderitemRepository;
    }

    public List<OrderItem> listOrdemItem(){
        return orderitemRepository.findAll();
    }

    public OrderItem createOrderItem(OrderItem orderitem){
        return orderitemRepository.save(orderitem);
    }

    public void deleteOrderItem(Long id){
        if(!orderitemRepository.existsById(id)){
            throw new RuntimeException("OrderItem not found");
        }

        orderitemRepository.deleteById(id);
    }

    public OrderItem updateOrderItem(OrderItem updateOrderItem, Long id){

        OrderItem orderitem = orderitemRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Product not found"));

        orderitem.setQuantity(updateOrderItem.getQuantity());
        orderitem.setUnitPrice(updateOrderItem.getUnitPrice());

        orderitem.setSubtotal(updateOrderItem.getUnitPrice().multiply(BigDecimal.valueOf(updateOrderItem.getQuantity())));

        return orderitemRepository.save(orderitem);
    }

}
