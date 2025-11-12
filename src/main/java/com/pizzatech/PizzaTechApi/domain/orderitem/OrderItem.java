package com.pizzatech.PizzaTechApi.domain.orderitem;

import com.pizzatech.PizzaTechApi.domain.order.Order;
import com.pizzatech.PizzaTechApi.domain.pizza.Pizza;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_ORDER_ITEM")
public class OrderItem {

    @Id
    @GeneratedValue
    private UUID id;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal subtotal;

    @ManyToOne
    @JoinColumn(name = "pizza_id")
    private Pizza pizza;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
