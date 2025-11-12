package com.pizzatech.PizzaTechApi.domain.vehicle;

import com.pizzatech.PizzaTechApi.domain.delivery.DeliveryPerson;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_VEHICLE")
public class Vehicle {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 50)
    private String model;

    @Column(length = 10)
    private String plate;

    @Column(length = 30)
    private String color;

    @OneToOne
    @JoinColumn(name = "delivery_person_id", unique = true, nullable = false)
    private DeliveryPerson deliveryPerson;
}
