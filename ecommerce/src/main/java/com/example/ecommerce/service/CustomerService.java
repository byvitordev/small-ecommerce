package com.example.ecommerce.service;

import java.util.List;
import com.example.ecommerce.model.Customer;


import org.springframework.stereotype.Service;
import com.example.ecommerce.repository.CustomerRepository;


@Service 
public class CustomerService {
    
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public List<Customer> listCustomers(){
        return customerRepository.findAll();
    }

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id){
        if(!customerRepository.existsById(id)){
            throw new RuntimeException("Customer not found");
        }

        customerRepository.deleteById(id);
    }

    public Customer updateCustomer(Customer updateCustomer, Long id){

        Customer customer = customerRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Customer not found"));

        customer.setName(updateCustomer.getName());
        customer.setEmail(updateCustomer.getEmail());

        return customerRepository.save(customer);
    }

    
}
