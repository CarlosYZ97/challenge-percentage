package com.proyecto.prueba.challengepercentage.infrastructure.config.advice;

import com.proyecto.prueba.challengepercentage.infrastructure.config.web.WebResponseBodyAdvice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;


@ControllerAdvice
@RequiredArgsConstructor
public class CustomResponseBodyAdvice extends WebResponseBodyAdvice {

}