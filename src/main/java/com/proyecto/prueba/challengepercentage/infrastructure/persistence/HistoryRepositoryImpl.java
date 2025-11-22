package com.proyecto.prueba.challengepercentage.infrastructure.persistence;

import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.domain.repository.HistoryRepository;
import com.proyecto.prueba.challengepercentage.infrastructure.persistence.entity.HistoryEntity;
import com.proyecto.prueba.challengepercentage.infrastructure.mapper.HistoryMapper;
import com.proyecto.prueba.challengepercentage.infrastructure.persistence.repository.HistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class HistoryRepositoryImpl implements HistoryRepository {

    private final HistoryJpaRepository jpaRepository;

    @Override
    @Async("taskExecutor")
    public void saveAsync(History history) {
        try {
            HistoryEntity entity = HistoryMapper.INSTANCE.toEntity(history);
            jpaRepository.save(entity);
            log.info("[HISTORY] Registro almacenado async en DB");
        } catch (Exception e) {
            log.error("[HISTORY] Error guardando historial: {}", e.getMessage());
        }
    }

    @Override
    public List<History> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(HistoryMapper.INSTANCE::toModel)
                .toList();
    }
}
