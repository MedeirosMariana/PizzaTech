package com.pizzatech.PizzaTechApi.domain.vehicle;

import java.util.UUID;

public record VehicleRecordDTO(
        String model,
        String plate,
        String color,
        UUID deliveryPersonId
) {}
