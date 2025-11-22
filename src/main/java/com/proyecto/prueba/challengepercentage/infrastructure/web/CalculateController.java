package com.proyecto.prueba.challengepercentage.infrastructure.web;

import com.proyecto.prueba.challengepercentage.application.usecase.CalculateUseCase;
import com.proyecto.prueba.challengepercentage.infrastructure.config.constant.PathConstant;
import com.proyecto.prueba.challengepercentage.infrastructure.mapper.CalculationMapper;
import com.proyecto.prueba.challengepercentage.infrastructure.mapper.HistoryMapper;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.CalculationRequestDto;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.CalculationResponseDto;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.HistoryResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/calculator")
@RequiredArgsConstructor
public class CalculateController {

    private final CalculateUseCase calculateUseCase;

    @PostMapping(PathConstant.CALCULATE_PERCENTAGE)
    @Operation(summary = "Calcula (a + b) aplicando un porcentaje dinámico", description = "Resultado de porcentaje se guarda en un historial de llamadas")
    public CalculationResponseDto calculate(@RequestBody CalculationRequestDto calculationRequestDto) {
        var domainRequest = CalculationMapper.INSTANCE.toDomain(calculationRequestDto);
        var dtoResponse =  calculateUseCase.calculate(domainRequest);

        return CalculationMapper.INSTANCE.toDto(dtoResponse);
    }

    @GetMapping(PathConstant.GET_HISTORY)
    @Operation(summary = "Obtiene el historial de operaciones", description = "Se obtiene todo el historial de llamados")
    public List<HistoryResponseDto> getHistory() {
        var histories =  calculateUseCase.getAllHistory();

        return histories.stream()
                .map(HistoryMapper.INSTANCE::toResponseDto)
                .toList();
    }

}
