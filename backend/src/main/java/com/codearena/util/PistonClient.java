package com.codearena.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * PistonClient handles code execution requests to the Piston API.
 * Supports multiple programming languages and manages request/response formatting.
 */
@Component
public class PistonClient {
    
    @Value("${piston.api.url}")
    private String pistonApiUrl;
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    public PistonClient(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }
    
    /**
     * Execute code with Piston API.
     * 
     * @param language Programming language identifier
     * @param code User-submitted code to execute
     * @param stdin Input data for the program
     * @return PistonResponse containing execution results
     */
    public PistonResponse execute(String language, String code, String stdin) {
        try {
            // Map frontend language names to Piston API language identifiers
            LanguageVersion langVersion = getLanguageVersion(language);
            
            // Construct request body for Piston API
            PistonRequest request = PistonRequest.builder()
                    .language(langVersion.language)
                    .version(langVersion.version)
                    .files(new PistonFile[]{
                        PistonFile.builder()
                                .content(code)
                                .build()
                    })
                    .stdin(stdin)
                    .build();
            
            // Send request to Piston API
            PistonResponse response = restTemplate.postForObject(
                    pistonApiUrl + "/execute",
                    request,
                    PistonResponse.class
            );
            
            return response;
        } catch (Exception e) {
            // Return error response if Piston API call fails
            return PistonResponse.builder()
                    .stdout("")
                    .stderr("Error executing code: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * Map language names to Piston API specifications.
     * 
     * @param language Frontend language name
     * @return LanguageVersion containing API language ID and version
     */
    private LanguageVersion getLanguageVersion(String language) {
        return switch (language.toUpperCase()) {
            case "PYTHON" -> new LanguageVersion("python", "3.10.0");
            case "JAVASCRIPT" -> new LanguageVersion("javascript", "18.15.0");
            case "CPP" -> new LanguageVersion("c++", "10.2.0");
            case "JAVA" -> new LanguageVersion("java", "15.0.2");
            default -> new LanguageVersion("python", "3.10.0");
        };
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PistonRequest {
        private String language;
        private String version;
        private PistonFile[] files;
        private String stdin;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PistonFile {
        private String content;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PistonResponse {
        private String stdout;
        private String stderr;
        private Integer exitCode;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    private static class LanguageVersion {
        private String language;
        private String version;
    }
}

