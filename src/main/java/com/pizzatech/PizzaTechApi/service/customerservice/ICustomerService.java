package com.pizzatech.PizzaTechApi.service.customerservice;

import com.pizzatech.PizzaTechApi.domain.customer.Customer;
import com.pizzatech.PizzaTechApi.domain.customer.CustomerRecordDTO;

import java.util.UUID;

public interface ICustomerService {
  public Customer create(CustomerRecordDTO customer);
  public Customer update(UUID customerId, CustomerRecordDTO customerDetails);
}
