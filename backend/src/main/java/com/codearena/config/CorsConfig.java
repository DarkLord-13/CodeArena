package com.codearena.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CorsConfig provides CORS configuration for the web layer.
 * Allows cross-origin requests from frontend applications during development.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    
    /**
     * Configure CORS mappings for all endpoints.
     * Allows requests from localhost:5173 (Vite dev server) with credentials.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173", "http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}

