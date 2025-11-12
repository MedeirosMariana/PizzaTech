package com.pizzatech.PizzaTechApi.repositories;

import com.pizzatech.PizzaTechApi.domain.pizza.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IPizzaRepository extends JpaRepository<Pizza, UUID> {}