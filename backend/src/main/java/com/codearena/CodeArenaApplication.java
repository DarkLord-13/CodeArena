package com.codearena;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CodeArenaApplication is the main entry point for the Spring Boot application.
 * Initializes the CodeArena backend server with all configurations and beans.
 */
@SpringBootApplication
public class CodeArenaApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(CodeArenaApplication.class, args);
    }
}

