package com.codearena.service;

import com.codearena.dto.response.AIExplainResponse;
import com.codearena.exception.UnauthorizedException;
import com.codearena.model.Problem;
import com.codearena.model.User;
import com.codearena.model.User.Subscription;
import com.codearena.repository.ProblemRepository;
import com.codearena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

/**
 * AIService provides AI-powered problem explanations using Claude API.
 * Integrates with Anthropic's Claude for generating coaching explanations.
 */
@Service
public class AIService {
    
    @Autowired
    private ProblemRepository problemRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Value("${ai.anthropic.apiKey}")
    private String apiKey;
    
    @Value("${ai.anthropic.apiUrl:https://api.anthropic.com/v1/messages}")
    private String apiUrl;
    
    /**
     * Generate an AI explanation for a problem.
     * Requires user to have PAID subscription.
     * 
     * @param problemSlug Problem identifier
     * @param username Username of requester
     * @return AIExplainResponse with Claude's explanation
     * @throws UnauthorizedException if user doesn't have PAID subscription
     */
    public AIExplainResponse explainProblem(String problemSlug, String username) {
        // Check user subscription
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Only PAID users can access AI explanations
        if (user.getSubscription() != Subscription.PAID) {
            throw new UnauthorizedException("AI explanations require a PAID subscription. Please upgrade.");
        }
        
        // Find problem
        Problem problem = problemRepository.findBySlug(problemSlug)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        // Call Claude API
        String explanation = callClaudeAPI(problem);
        
        // Return response
        return AIExplainResponse.builder()
                .explanation(explanation)
                .problemSlug(problemSlug)
                .build();
    }
    
    /**
     * Call Claude API to generate problem explanation.
     * Sends problem details and receives coaching explanation.
     * 
     * @param problem The problem to explain
     * @return Claude's explanation as markdown
     */
    private String callClaudeAPI(Problem problem) {
        try {
            // Build request to Claude API
            ObjectNode requestBody = objectMapper.createObjectNode();
            requestBody.put("model", "claude-sonnet-4-20250514");
            requestBody.put("max_tokens", 1024);
            
            ArrayNode messages = objectMapper.createArrayNode();
            ObjectNode message = objectMapper.createObjectNode();
            message.put("role", "user");
            
            // Construct prompt for Claude
            String prompt = String.format(
                "You are a coding interview coach. Explain this problem clearly in markdown:\n\n" +
                "**Title:** %s\n\n" +
                "**Description:**\n%s\n\n" +
                "**Constraints:**\n%s\n\n" +
                "Please provide:\n" +
                "1. Plain English explanation of what the problem is asking\n" +
                "2. Key insight / intuition to solve it (NO full solution code)\n" +
                "3. Recommended approach / algorithm\n" +
                "4. Expected time and space complexity\n" +
                "Format your response in clean markdown with sections.",
                problem.getTitle(),
                problem.getDescription(),
                problem.getConstraints() != null ? problem.getConstraints() : "No specific constraints"
            );
            
            message.put("content", prompt);
            messages.add(message);
            requestBody.set("messages", messages);
            
            // Call Claude API with authentication
            String response = restTemplate.postForObject(
                    apiUrl,
                    createRequest(requestBody),
                    String.class
            );
            
            // Parse Claude response to extract explanation
            JsonNode responseNode = objectMapper.readTree(response);
            String explanation = responseNode
                    .path("content")
                    .path(0)
                    .path("text")
                    .asText("Unable to generate explanation");
            
            return explanation;
            
        } catch (Exception e) {
            // Return error message if Claude API call fails
            return "Unable to generate explanation at this time. Error: " + e.getMessage();
        }
    }
    
    /**
     * Create HTTP request with proper authentication headers for Claude API.
     * 
     * @param body Request body as ObjectNode
     * @return HttpEntity with headers and body
     */
    private org.springframework.http.HttpEntity<String> createRequest(ObjectNode body) throws Exception {
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.set("x-api-key", apiKey);
        headers.set("anthropic-version", "2023-06-01");
        headers.set("content-type", "application/json");
        
        return new org.springframework.http.HttpEntity<>(objectMapper.writeValueAsString(body), headers);
    }
}

