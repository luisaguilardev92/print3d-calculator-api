package com.luis.print3d.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double precioPorKilo;

    private Double precioPorHora;

    private Double margenGananciaPorcentaje;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore   
    private User user;
}
