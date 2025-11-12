package com.pizzatech.PizzaTechApi.service.customerservice;

import com.pizzatech.PizzaTechApi.domain.customer.Customer;
import com.pizzatech.PizzaTechApi.domain.customer.CustomerRecordDTO;
import com.pizzatech.PizzaTechApi.repositories.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService implements ICustomerService {

    @Autowired
    private ICustomerRepository ICustomerRepository;

    @Override
    public Customer create(CustomerRecordDTO customer){
      Customer newCustomer = new Customer();

        newCustomer.setName(customer.name());
        newCustomer.setPhone(customer.phone());
        newCustomer.setEmail(customer.email());

        return ICustomerRepository.save(newCustomer);
    }

    @Override
    public Customer update(UUID customerId, CustomerRecordDTO customerDetails){
        Optional<Customer> customerOptional = ICustomerRepository.findById(customerId);

        if (customerOptional.isPresent()) throw new RuntimeException("Cliente não encontrado com ID: " + customerId);

        Customer existingCustomer = customerOptional.get();

        existingCustomer.setName(customerDetails.name());
        existingCustomer.setPhone(customerDetails.phone());
        existingCustomer.setEmail(customerDetails.email());

        return ICustomerRepository.save(existingCustomer);
    }
}
