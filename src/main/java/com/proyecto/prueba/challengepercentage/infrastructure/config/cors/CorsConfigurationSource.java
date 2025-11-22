package com.proyecto.prueba.challengepercentage.infrastructure.config.cors;

import com.proyecto.prueba.challengepercentage.infrastructure.config.property.CorsProperties;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

public class CorsConfigurationSource extends UrlBasedCorsConfigurationSource {

    public CorsConfigurationSource(CorsProperties corsProperties) {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedHeaders(corsProperties.getAllowedHeaders());
        configuration.setAllowedMethods(corsProperties.getAllowedMethods());
        configuration.setAllowedOrigins(corsProperties.getAllowedOrigins());
        configuration.setAllowCredentials(corsProperties.isAllowCredentials());
        registerCorsConfiguration(corsProperties.getPath(), configuration);
    }

}
