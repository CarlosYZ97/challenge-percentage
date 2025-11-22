package com.proyecto.prueba.challengepercentage.domain.service;

import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.domain.repository.HistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HistoryDomainService {

    private final HistoryRepository historyRepository;

    public void register(String endpoint, String request, String response, String error) {

        History history = History.builder()
                .endpoint(endpoint)
                .request(request)
                .response(response)
                .error(error)
                .timestamp(LocalDateTime.now())
                .build();

        historyRepository.saveAsync(history);
    }

    public List<History> getAll() {
        return historyRepository.findAll();
    }

}
