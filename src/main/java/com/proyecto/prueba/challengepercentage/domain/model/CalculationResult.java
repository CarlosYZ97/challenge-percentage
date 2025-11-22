package com.proyecto.prueba.challengepercentage.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CalculationResult {
    private Double number1;
    private Double number2;
    private Double percentage;
    private Double result;
}
