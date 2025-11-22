package com.proyecto.prueba.challengepercentage.infrastructure.web.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HistoryResponseDto {

    private Long id;
    private String endpoint;
    private String request;
    private String response;
    private String error;
    private LocalDateTime timestamp;

}
