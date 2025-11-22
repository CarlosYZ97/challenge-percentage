package com.proyecto.prueba.challengepercentage.application.service;

import com.proyecto.prueba.challengepercentage.application.usecase.CalculateUseCase;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResponse;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResult;
import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.domain.service.HistoryDomainService;
import com.proyecto.prueba.challengepercentage.domain.service.PercentageDomainService;
import com.proyecto.prueba.challengepercentage.infrastructure.config.constant.PathConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CalculateApplicationService implements CalculateUseCase {

    private final PercentageDomainService percentageDomainService;
    private final HistoryDomainService historyDomainService;

    @Override
    public CalculationResponse calculate(CalculationRequest request) {

        try {
            CalculationResult result = percentageDomainService.calculate(request);

            CalculationResponse response = CalculationResponse.builder()
                    .number1(result.getNumber1())
                    .number2(result.getNumber2())
                    .percentage(result.getPercentage())
                    .result(result.getResult())
                    .build();

            historyDomainService.register(
                    PathConstant.CALCULATE_PERCENTAGE,
                    request.toString(),
                    response.toString(),
                    null
            );

            return response;

        } catch (Exception e) {

            historyDomainService.register(
                    PathConstant.CALCULATE_PERCENTAGE,
                    request.toString(),
                    null,
                    e.getMessage()
            );

            throw e;
        }
    }

    @Override
    public List<History> getAllHistory() {
        return historyDomainService.getAll();
    }
}
