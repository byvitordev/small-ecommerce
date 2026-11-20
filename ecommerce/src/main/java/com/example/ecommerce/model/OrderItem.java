package com.example.ecommerce.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column 
    private int quantity;
    
    private BigDecimal unitPrice;
    private BigDecimal subtotal;

    @ManyToOne 
    @JoinColumn(name="order_id")
    private Order orderId;

    @ManyToOne 
    @JoinColumn(name="product_id")
    private Product productId;
}
