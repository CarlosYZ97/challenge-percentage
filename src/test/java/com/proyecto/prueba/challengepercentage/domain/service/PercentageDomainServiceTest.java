package com.proyecto.prueba.challengepercentage.domain.service;

import com.proyecto.prueba.challengepercentage.domain.gateway.PercentageExternalServiceGateway;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResult;
import com.proyecto.prueba.challengepercentage.domain.repository.PercentageCacheRepository;
import com.proyecto.prueba.challengepercentage.infrastructure.config.constant.ErrorConstant;
import com.proyecto.prueba.challengepercentage.infrastructure.config.web.exception.WebException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class PercentageDomainServiceTest {

    private PercentageExternalServiceGateway externalGateway;
    private PercentageCacheRepository cacheRepository;
    private PercentageDomainService service;

    @BeforeEach
    void setup() {
        externalGateway = mock(PercentageExternalServiceGateway.class);
        cacheRepository = mock(PercentageCacheRepository.class);
        service = new PercentageDomainService(externalGateway, cacheRepository);
    }

    @Test
    void calculate_WhenExternalServiceOK_ReturnsCorrectResultAndSavesCache() {

        CalculationRequest request = CalculationRequest.builder()
                .number1(10.0)
                .number2(20.0)
                .build();

        when(externalGateway.getPercentage()).thenReturn(0.1);

        CalculationResult result = service.calculate(request);

        assertEquals(10.0, result.getNumber1());
        assertEquals(20.0, result.getNumber2());
        assertEquals(0.1, result.getPercentage());
        assertEquals(33.0, result.getResult());

        verify(cacheRepository, times(1)).savePercentage(0.1);
    }

    @Test
    void calculate_WhenExternalFails_UsesCache() {

        CalculationRequest request = CalculationRequest.builder()
                .number1(10.0)
                .number2(20.0)
                .build();

        when(externalGateway.getPercentage()).thenThrow(new RuntimeException("External error"));
        when(cacheRepository.getPercentage()).thenReturn(Optional.of(0.2));

        CalculationResult result = service.calculate(request);

        assertEquals(10.0, result.getNumber1());
        assertEquals(20.0, result.getNumber2());
        assertEquals(0.2, result.getPercentage());
        assertEquals(36.0, result.getResult());
    }

    @Test
    void calculate_WhenExternalFailsAndCacheEmpty_ThrowsException() {

        CalculationRequest request = CalculationRequest.builder()
                .number1(10.0)
                .number2(20.0)
                .build();

        when(externalGateway.getPercentage()).thenThrow(new RuntimeException("Ext fail"));
        when(cacheRepository.getPercentage()).thenReturn(Optional.empty());

        WebException ex = assertThrows(WebException.class, () -> service.calculate(request));

        assertEquals(ErrorConstant.ERROR_GET_PERCENTAGE, ex.getCode());
    }

}
