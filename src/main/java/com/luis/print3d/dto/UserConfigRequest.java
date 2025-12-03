package com.luis.print3d.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserConfigRequest {
    private Double precioPorKilo;
    private Double precioPorHora;
    private Double margenGananciaPorcentaje;
}
