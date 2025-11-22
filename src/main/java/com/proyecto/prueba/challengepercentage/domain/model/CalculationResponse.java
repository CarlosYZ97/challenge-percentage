package com.proyecto.prueba.challengepercentage.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalculationResponse {

    private double number1;
    private double number2;
    private double percentage;
    private double result;

}
