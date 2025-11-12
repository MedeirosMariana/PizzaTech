package com.pizzatech.PizzaTechApi.domain.orderitem;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemRecordDTO(
        int quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal,
        UUID orderId,
        UUID pizzaId
) {}
