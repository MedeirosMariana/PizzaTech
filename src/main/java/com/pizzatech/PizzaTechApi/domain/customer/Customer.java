package com.pizzatech.PizzaTechApi.domain.customer;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@NoArgsConstructor @AllArgsConstructor
@Table(name = "TB_CUSTOMER")
public class Customer {

  @Id
  @GeneratedValue
  private UUID id;

  @Getter @Setter
  @Column(length = 100)
  private String name;

  @Getter @Setter
  @Column(length = 20)
  private String phone;

  @Getter @Setter
  @Column(length = 200)
  private String email;
}
