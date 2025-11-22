package com.proyecto.prueba.challengepercentage;

import com.proyecto.prueba.challengepercentage.infrastructure.config.cors.EnableCors;
import com.proyecto.prueba.challengepercentage.infrastructure.config.web.message.WebMessageSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;

@EnableCors
@SpringBootApplication
public class ChallengeBackendPercentageApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChallengeBackendPercentageApplication.class, args);
    }

    @Bean(name = "messageSource")
    public MessageSource messageSource() {
        WebMessageSource messageSource = new WebMessageSource("default", 60, "classpath:i18n/messages", "classpath:i18n/messages-legacy");
        return messageSource;
    }

}
