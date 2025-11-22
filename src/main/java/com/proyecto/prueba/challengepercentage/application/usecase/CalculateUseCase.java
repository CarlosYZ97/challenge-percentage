package com.proyecto.prueba.challengepercentage.application.usecase;

import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResponse;
import com.proyecto.prueba.challengepercentage.domain.model.History;

import java.util.List;

public interface CalculateUseCase {

    CalculationResponse calculate(CalculationRequest request);
    List<History> getAllHistory();

}
