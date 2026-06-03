package com.muniatech.rentalvehicle.entity;

import com.muniatech.rentalvehicle.enums.RoleName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)           // stocké comme VARCHAR → lisible en base
  @Column(nullable = false, unique = true, length = 50)
  private RoleName name;
}