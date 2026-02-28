package com.bank.app.service;

import com.bank.app.model.Customer;
import com.bank.app.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private  final CustomerRepository customerRepository;


    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomersById(Long id){
        //return customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Is Not Found"));
        return  customerRepository.findById(id);
    }

    public  Customer updateCustomer(Long id  , Customer updateCustomer){

        return customerRepository.findById(id).map(existing->{
            existing.setFirstName(updateCustomer.getFirstName());
            existing.setLastName(updateCustomer.getLastName());
            existing.setPhoneNumber(updateCustomer.getPhoneNumber());
            existing.setEmail(updateCustomer.getEmail());

            return customerRepository.save(existing);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Is Not Found"));


       /* Customer customer1 = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Is Not Found"));
        customer.setId(id);
        return customerRepository.save(customer);*/
    }

    public void deleteCustomer(Long id){

        if(!customerRepository.existsById(id)){
            throw  new RuntimeException("Customer Is Not Found with id " + id);
        }
        customerRepository.deleteById(id);



//        Customer customer = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer Is Not Found"));
//        customerRepository.delete(customer);
//        return "Customer with customerId: " + id + " Deleted SuccessFully";
    }
}
