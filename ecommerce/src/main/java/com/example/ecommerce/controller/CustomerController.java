package com.example.ecommerce.controller;

import com.example.ecommerce.dto.CustomerResponseDTO;
import com.example.ecommerce.model.Customer;
import com.example.ecommerce.service.CustomerService;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping("/api/customer")
public class CustomerController {
    
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }


    @GetMapping
    public List<Customer> listCustomer() {
        return customerService.listCustomers();
    }
    
    @GetMapping("/{id}")
    public CustomerResponseDTO getCustomer(@PathVariable Long id) {
        return customerService.findCustomer(id);
    }

    @PostMapping
    public Customer postMethodName(@RequestBody Customer entity) {
        return customerService.createCustomer(entity);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return "Customer Deleted";
    }

    @PutMapping("/{id}")
    public CustomerResponseDTO putMethodName(@RequestBody CustomerResponseDTO entity, @PathVariable Long id) {
        return customerService.updateCustomer(entity, id);
    }
    

}
