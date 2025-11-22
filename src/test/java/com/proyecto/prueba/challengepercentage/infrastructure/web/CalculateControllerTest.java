package com.proyecto.prueba.challengepercentage.infrastructure.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.proyecto.prueba.challengepercentage.application.usecase.CalculateUseCase;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResponse;
import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.CalculationRequestDto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(CalculateController.class)
public class CalculateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CalculateUseCase calculateUseCase;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void calculate_Returns200AndResponse() throws Exception {

        CalculationRequestDto requestDto = new CalculationRequestDto();
        requestDto.setNumber1(10.0);
        requestDto.setNumber2(20.0);

        CalculationResponse mockResponse = CalculationResponse.builder()
                .number1(10.0)
                .number2(20.0)
                .percentage(0.1)
                .result(33.0)
                .build();

        Mockito.when(calculateUseCase.calculate(any())).thenReturn(mockResponse);

        mockMvc.perform(post("/api/v1/calculator/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.number1").value(10.0))
                .andExpect(jsonPath("$.data.number2").value(20.0))
                .andExpect(jsonPath("$.data.percentage").value(0.1))
                .andExpect(jsonPath("$.data.result").value(33.0));
    }

    @Test
    void getHistory_Returns200WithList() throws Exception {

        History history = History.builder()
                .id(1L)
                .endpoint("/api/v1/calculator/calculate")
                .request("CalculationRequestDto(number1=10, number2=20)")
                .response("CalculationResponseDto(result=33.0)")
                .error(null)
                .timestamp(LocalDateTime.now())
                .build();

        Mockito.when(calculateUseCase.getAllHistory())
                .thenReturn(List.of(history));

        mockMvc.perform(get("/api/v1/calculator/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].id").value(1L))
                .andExpect(jsonPath("$.data[0].endpoint").value("/api/v1/calculator/calculate"))
                .andExpect(jsonPath("$.data[0].request").exists())
                .andExpect(jsonPath("$.data[0].response").exists())
                .andExpect(jsonPath("$.data[0].timestamp").exists());
    }

}
