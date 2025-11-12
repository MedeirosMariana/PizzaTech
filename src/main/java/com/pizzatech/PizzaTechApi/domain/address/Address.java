package com.pizzatech.PizzaTechApi.domain.address;

import com.pizzatech.PizzaTechApi.domain.customer.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_ADDRESS")
public class Address {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 100)
    private String street;

    @Column(length = 10)
    private String number;

    @Column(length = 60)
    private String neighborhood;

    @Column(length = 60)
    private String city;

    @Column(length = 10)
    private String zipCode;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
