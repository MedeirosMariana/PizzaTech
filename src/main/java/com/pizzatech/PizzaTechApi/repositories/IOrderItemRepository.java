package com.pizzatech.PizzaTechApi.repositories;

import com.pizzatech.PizzaTechApi.domain.orderitem.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IOrderItemRepository extends JpaRepository<OrderItem, UUID> {}