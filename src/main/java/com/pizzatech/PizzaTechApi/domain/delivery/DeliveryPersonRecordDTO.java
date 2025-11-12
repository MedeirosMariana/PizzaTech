package com.pizzatech.PizzaTechApi.domain.delivery;

import java.util.UUID;

public record DeliveryPersonRecordDTO(
        String name,
        String phone,
        UUID vehicleId
) {}
