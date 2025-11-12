package com.pizzatech.PizzaTechApi.domain.ingredient;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_INGREDIENT")
public class Ingredient {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 80)
    private String name;

    private Integer quantity;
}
