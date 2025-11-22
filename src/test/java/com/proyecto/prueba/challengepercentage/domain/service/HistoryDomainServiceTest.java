package com.proyecto.prueba.challengepercentage.domain.service;

import com.proyecto.prueba.challengepercentage.domain.model.History;
import com.proyecto.prueba.challengepercentage.domain.repository.HistoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HistoryDomainServiceTest {

    private HistoryRepository historyRepository;
    private HistoryDomainService historyDomainService;

    @BeforeEach
    void setup() {
        historyRepository = mock(HistoryRepository.class);
        historyDomainService = new HistoryDomainService(historyRepository);
    }

    @Test
    void register_SendsCorrectHistoryToRepository() {

        historyDomainService.register(
                "/api/v1/test",
                "req",
                "res",
                null
        );

        ArgumentCaptor<History> captor = ArgumentCaptor.forClass(History.class);
        verify(historyRepository, times(1)).saveAsync(captor.capture());

        History saved = captor.getValue();

        assertEquals("/api/v1/test", saved.getEndpoint());
        assertEquals("req", saved.getRequest());
        assertEquals("res", saved.getResponse());
        assertNull(saved.getError());
        assertNotNull(saved.getTimestamp());
    }

    @Test
    void getAll_ReturnsHistoryListFromRepository() {

        History h = History.builder()
                .id(1L)
                .endpoint("/api/v1/test")
                .request("req")
                .response("res")
                .timestamp(LocalDateTime.now())
                .build();

        when(historyRepository.findAll()).thenReturn(List.of(h));

        List<History> result = historyDomainService.getAll();

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals("/api/v1/test", result.get(0).getEndpoint());

        verify(historyRepository, times(1)).findAll();
    }

}
