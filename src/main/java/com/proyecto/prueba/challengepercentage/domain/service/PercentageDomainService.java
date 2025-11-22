package com.proyecto.prueba.challengepercentage.domain.service;

import com.proyecto.prueba.challengepercentage.domain.gateway.PercentageExternalServiceGateway;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResult;
import com.proyecto.prueba.challengepercentage.domain.repository.PercentageCacheRepository;
import com.proyecto.prueba.challengepercentage.infrastructure.config.constant.ErrorConstant;
import com.proyecto.prueba.challengepercentage.infrastructure.config.web.exception.WebException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PercentageDomainService {

    private final PercentageExternalServiceGateway percentageExternalServiceGateway;
    private final PercentageCacheRepository percentageCacheRepository;

    public CalculationResult calculate(CalculationRequest request) {

        double base = request.getNumber1() + request.getNumber2();
        Double percentage;

        try {
            percentage = percentageExternalServiceGateway.getPercentage();
            percentageCacheRepository.savePercentage(percentage);

        } catch (Exception ex) {

            percentage = percentageCacheRepository.getPercentage()
                    .orElseThrow(() ->
                            new WebException(ErrorConstant.ERROR_GET_PERCENTAGE , HttpStatus.INTERNAL_SERVER_ERROR.value())
                    );
        }

        Double result = base + (base * percentage);
        return CalculationResult.builder()
                .number1(request.getNumber1())
                .number2(request.getNumber2())
                .percentage(percentage)
                .result(result)
                .build();
    }

}
