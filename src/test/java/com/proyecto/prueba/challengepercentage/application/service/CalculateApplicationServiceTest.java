package com.proyecto.prueba.challengepercentage.application.service;

import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResponse;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResult;
import com.proyecto.prueba.challengepercentage.domain.service.HistoryDomainService;
import com.proyecto.prueba.challengepercentage.domain.service.PercentageDomainService;
import com.proyecto.prueba.challengepercentage.infrastructure.config.constant.PathConstant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CalculateApplicationServiceTest {

    private PercentageDomainService percentageDomainService;
    private HistoryDomainService historyDomainService;
    private CalculateApplicationService service;

    @BeforeEach
    void setup() {
        percentageDomainService = mock(PercentageDomainService.class);
        historyDomainService = mock(HistoryDomainService.class);
        service = new CalculateApplicationService(percentageDomainService, historyDomainService);
    }

    @Test
    void calculate_ReturnsResponseAndRegistersHistory() {
        CalculationRequest request = CalculationRequest.builder()
                .number1(10.0)
                .number2(20.0)
                .build();

        CalculationResult result = CalculationResult.builder()
                .number1(10.0)
                .number2(20.0)
                .percentage(0.1)
                .result(33.0)
                .build();

        when(percentageDomainService.calculate(request)).thenReturn(result);

        CalculationResponse response = service.calculate(request);

        assertEquals(10.0, response.getNumber1());
        assertEquals(20.0, response.getNumber2());
        assertEquals(0.1, response.getPercentage());
        assertEquals(33.0, response.getResult());

        ArgumentCaptor<String> endpointCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> requestCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> responseCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> errorCaptor = ArgumentCaptor.forClass(String.class);

        verify(historyDomainService, times(1)).register(
                endpointCaptor.capture(),
                requestCaptor.capture(),
                responseCaptor.capture(),
                errorCaptor.capture()
        );

        assertEquals(PathConstant.CALCULATE_PERCENTAGE, endpointCaptor.getValue());
        assertTrue(requestCaptor.getValue().contains("number1=10"));
        assertTrue(responseCaptor.getValue().contains("result=33.0"));
        assertNull(errorCaptor.getValue());
    }

    @Test
    void calculate_WhenDomainThrowsException_RegistersErrorAndPropagates() {

        CalculationRequest request = CalculationRequest.builder()
                .number1(10.0)
                .number2(20.0)
                .build();

        RuntimeException ex = new RuntimeException("Failed");

        when(percentageDomainService.calculate(request)).thenThrow(ex);

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            service.calculate(request);
        });

        assertEquals("Failed", thrown.getMessage());

        verify(historyDomainService).register(
                eq(PathConstant.CALCULATE_PERCENTAGE),
                contains("number1=10"),
                isNull(),
                eq("Failed")
        );
    }

    @Test
    void getAllHistory_ReturnsDomainList() {

        when(historyDomainService.getAll()).thenReturn(List.of());

        List<?> result = service.getAllHistory();

        assertNotNull(result);
        verify(historyDomainService, times(1)).getAll();
    }

}
