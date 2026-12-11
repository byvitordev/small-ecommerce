package com.example.ecommerce.service;

import java.util.List;

import com.example.ecommerce.dto.CustomerResponseDTO;
import com.example.ecommerce.model.Customer;


import org.springframework.stereotype.Service;
import com.example.ecommerce.repository.CustomerRepository;


@Service 
public class CustomerService {
    
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public CustomerResponseDTO findCustomer(Long id){

        Customer customer = customerRepository.findById(id).orElseThrow(()->
        new RuntimeException("Customer not found"));

        CustomerResponseDTO dto = new CustomerResponseDTO(
            customer.getId(),
            customer.getName(),
            customer.getEmail()
        );

        return dto;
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

    public CustomerResponseDTO updateCustomer(CustomerResponseDTO entity, Long id){

        Customer customer = customerRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Customer not found"));

        customer.setName(entity.name());
        customer.setEmail(entity.email());

        Customer updatedCustomer = customerRepository.save(customer);

        CustomerResponseDTO dto = new CustomerResponseDTO(
            updatedCustomer.getId(),
            updatedCustomer.getName(),
            updatedCustomer.getEmail()
        );

        return dto;
    }

    
}
