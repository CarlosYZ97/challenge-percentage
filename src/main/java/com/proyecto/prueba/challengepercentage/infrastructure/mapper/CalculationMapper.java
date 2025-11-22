package com.proyecto.prueba.challengepercentage.infrastructure.mapper;

import com.proyecto.prueba.challengepercentage.domain.model.CalculationRequest;
import com.proyecto.prueba.challengepercentage.domain.model.CalculationResponse;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.CalculationRequestDto;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.CalculationResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CalculationMapper {

    CalculationMapper INSTANCE = Mappers.getMapper(CalculationMapper.class);

    CalculationRequest toDomain(CalculationRequestDto dto);

    CalculationResponseDto toDto(CalculationResponse domain);

}
