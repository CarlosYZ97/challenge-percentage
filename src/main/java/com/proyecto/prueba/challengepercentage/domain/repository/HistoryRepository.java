package com.proyecto.prueba.challengepercentage.domain.repository;

import com.proyecto.prueba.challengepercentage.domain.model.History;

import java.util.List;

public interface HistoryRepository {

    void saveAsync(History history);
    List<History> findAll();

}
