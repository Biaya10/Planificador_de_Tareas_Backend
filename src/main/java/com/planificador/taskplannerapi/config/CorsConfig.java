package com.planificador.taskplannerapi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer { //esto configura el CORS para permitir solicitudes desde el frontend

    // Lista de dominios permitidos, viene de cors.allowed-origins en application.properties
    // (en produccion se llena con la variable de entorno CORS_ALLOWED_ORIGINS)
    @Value("${cors.allowed-origins}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns(allowedOrigins) // acepta tambien comodines como https://*.pages.dev
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
