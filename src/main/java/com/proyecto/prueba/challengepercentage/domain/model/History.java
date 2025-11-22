package com.proyecto.prueba.challengepercentage.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class History {

    private Long id;
    private String endpoint;
    private String request;
    private String response;
    private String error;
    private LocalDateTime timestamp;

}
