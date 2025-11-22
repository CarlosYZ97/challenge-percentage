package com.proyecto.prueba.challengepercentage.domain.repository;

import java.util.Optional;

public interface PercentageCacheRepository {

    void savePercentage(Double percentage);
    Optional<Double> getPercentage();

}
