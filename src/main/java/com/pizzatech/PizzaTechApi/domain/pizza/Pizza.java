package com.pizzatech.PizzaTechApi.domain.pizza;

import com.pizzatech.PizzaTechApi.domain.ingredient.Ingredient;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_PIZZA")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(length = 80)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 20)
    private String size;

    private BigDecimal basePrice;

    @Column(length = 50)
    private String category;

    private Integer preparationTime;

    private Boolean available;

    @ManyToMany
    @JoinTable(
            name = "TB_PIZZA_INGREDIENT",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id")
    )
    private Set<Ingredient> ingredients;
}
