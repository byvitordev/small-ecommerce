package com.example.ecommerce.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController 
@RequestMapping("/api/products")
public class ProductController {
    
    private final ProductService productservice;

    public ProductController(ProductService productService){
        this.productservice = productService;
    }

    @GetMapping
    public List<Product> listProduct() {
        return productservice.listProducts();
    }
    
    @GetMapping("/{id}")
    public Optional<Product> getProduct(@PathVariable Long id) {
        return productservice.findProduct(id);
    }

    @PostMapping
    public Product postMethodName(@RequestBody Product entity) {
        return productservice.createProduct(entity);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        productservice.deleteProduct(id);
        return "Product Deleted";
    }

    @PutMapping("/{id}")
    public Product putMethodName(@RequestBody Product entity, @PathVariable Long id) {
        return productservice.updateProduct(entity, id);
    }
}
