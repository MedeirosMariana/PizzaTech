package com.pizzatech.PizzaTechApi.domain.address;

import java.util.UUID;

public record AddressRecordDTO(
        String street,
        String number,
        String neighborhood,
        String city,
        String zipCode,
        UUID customerId
) {}
