package com.pizzatech.PizzaTechApi.domain.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderRecordDTO(
        LocalDateTime dateTime,
        String status,
        BigDecimal totalValue,
        String paymentMethod,
        UUID customerId,
        UUID deliveryPersonId,
        UUID addressId
) {}
