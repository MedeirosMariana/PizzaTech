package com.pizzatech.PizzaTechApi.repositories;

import com.pizzatech.PizzaTechApi.domain.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IOrderRepository extends JpaRepository<Order, UUID> {}