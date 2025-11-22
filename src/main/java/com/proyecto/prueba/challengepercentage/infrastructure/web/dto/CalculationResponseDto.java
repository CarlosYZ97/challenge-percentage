package com.proyecto.prueba.challengepercentage.infrastructure.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalculationResponseDto {

    private double number1;
    private double number2;
    private double percentage;
    private double result;

}
