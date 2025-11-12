package com.pizzatech.PizzaTechApi.domain.order;

import com.pizzatech.PizzaTechApi.domain.customer.Customer;
import com.pizzatech.PizzaTechApi.domain.delivery.DeliveryPerson;
import com.pizzatech.PizzaTechApi.domain.address.Address;
import com.pizzatech.PizzaTechApi.domain.orderitem.OrderItem;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_ORDER")
public class Order {

    @Id
    @GeneratedValue
    private UUID id;

    private LocalDateTime dateTime;

    @Column(length = 30)
    private String status;

    private BigDecimal totalValue;

    @Column(length = 20)
    private String paymentMethod;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "delivery_person_id")
    private DeliveryPerson deliveryPerson;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;
}
