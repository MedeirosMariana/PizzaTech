package com.pizzatech.PizzaTechApi.repositories;

import com.pizzatech.PizzaTechApi.domain.ingredient.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IIngredientRepository extends JpaRepository<Ingredient, UUID> {}