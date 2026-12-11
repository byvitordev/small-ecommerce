package com.example.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> listProducts(){
        return productRepository.findAll();
    }

    public Optional<Product> findProduct(Long id){
        return productRepository.findById(id);
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public void deleteProduct(Long id){
        if(!productRepository.existsById(id)){
            throw new RuntimeException("Product not found");
        }

        productRepository.deleteById(id);
    }

    public Product updateProduct(Product updateProduct, Long id){

        Product product = productRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Product not found"));

        product.setName(updateProduct.getName());
        product.setPrice(updateProduct.getPrice());
        product.setStock(updateProduct.getStock());

        return productRepository.save(product);
    }

}
