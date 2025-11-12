package com.pizzatech.PizzaTechApi.domain.pizza;

import java.math.BigDecimal;

public record PizzaRecordDTO(
        String name,
        String description,
        BigDecimal size,
        BigDecimal basePrice,
        String category,
        int preparationTime,
        boolean available
) {}
