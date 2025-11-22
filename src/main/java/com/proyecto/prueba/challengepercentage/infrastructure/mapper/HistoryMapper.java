package com.proyecto.prueba.challengepercentage.infrastructure.mapper;

import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.infrastructure.persistence.entity.HistoryEntity;
import com.proyecto.prueba.challengepercentage.infrastructure.web.dto.HistoryResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface HistoryMapper {

    HistoryMapper INSTANCE = Mappers.getMapper(HistoryMapper.class);
    HistoryEntity toEntity(History history);
    History toModel(HistoryEntity entity);

    HistoryResponseDto toResponseDto(History history);

}
