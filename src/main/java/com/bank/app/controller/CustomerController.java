package com.bank.app.controller;

import com.bank.app.model.Customer;
import com.bank.app.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> createdCustomer(@RequestBody Customer customer){
       return ResponseEntity.ok(customerService.createCustomer(customer));
    }
    @GetMapping 
    public ResponseEntity<List<Customer>> getAllCustomer(){
       return ResponseEntity.ok(customerService.getAllCustomers());
    }
    @GetMapping ("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
     return customerService.getCustomersById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping ("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id , @RequestBody Customer updatedCustomer)  {
        try {
            return  ResponseEntity.ok(customerService.updateCustomer(id , updatedCustomer));
        } catch (RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id )  {
        try {
              customerService.deleteCustomer(id);
              return ResponseEntity.ok("Customer Deleted SuccessFully");
        } catch (RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }
}
