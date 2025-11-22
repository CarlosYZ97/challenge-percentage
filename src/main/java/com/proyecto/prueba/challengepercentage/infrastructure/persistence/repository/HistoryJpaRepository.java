package com.proyecto.prueba.challengepercentage.infrastructure.persistence.repository;

import com.proyecto.prueba.challengepercentage.infrastructure.persistence.entity.HistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryJpaRepository extends JpaRepository<HistoryEntity, Long> {
}
