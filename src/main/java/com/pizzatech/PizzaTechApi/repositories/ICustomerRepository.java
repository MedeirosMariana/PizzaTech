package com.pizzatech.PizzaTechApi.repositories;

import com.pizzatech.PizzaTechApi.domain.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ICustomerRepository extends JpaRepository<Customer, UUID> {}
