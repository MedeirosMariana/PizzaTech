package com.pizzatech.PizzaTechApi.domain.delivery;

import com.pizzatech.PizzaTechApi.domain.vehicle.Vehicle;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_DELIVERY_PERSON")
public class DeliveryPerson {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 100)
    private String name;

    @Column(length = 20)
    private String phone;

    @OneToOne(mappedBy = "deliveryPerson", cascade = CascadeType.ALL, orphanRemoval = true)
    private Vehicle vehicle;
}
