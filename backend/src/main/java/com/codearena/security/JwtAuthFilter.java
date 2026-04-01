package com.codearena.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * JwtAuthFilter is a Spring Security filter that processes JWT tokens in HTTP requests.
 * Extracts JWT from Authorization header, validates it, and sets authentication context.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    
    /**
     * Process JWT token from incoming request.
     * Called once per request to extract and validate JWT token.
     * Sets SecurityContext if valid token is found.
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        try {
            // Extract JWT token from Authorization header
            String authHeader = request.getHeader("Authorization");
            String jwt = null;
            String username = null;
            
            // Check if header contains Bearer token
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                jwt = authHeader.substring(7); // Remove "Bearer " prefix
                
                // Validate token and extract username
                if (jwtService.isTokenValid(jwt)) {
                    username = jwtService.extractUsername(jwt);
                }
            }
            
            // If valid token and username found, set authentication context
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // Load user details from database
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                // Create and set authentication token
                UsernamePasswordAuthenticationToken authToken = 
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );
                
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        } catch (Exception e) {
            // If any error occurs during token processing, continue without authentication
            logger.error("Cannot set user authentication in security context", e);
        }
        
        // Continue filter chain
        filterChain.doFilter(request, response);
    }
}

