package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * UserProfileResponse DTO for returning user profile information.
 * Includes user stats, solved problems, and heatmap data.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
    
    private Long id;
    private String username;
    private String email;
    private String role;
    private String subscription;
    private LocalDateTime createdAt;
    private Integer totalSolved;
    private Integer easySolved;
    private Integer mediumSolved;
    private Integer hardSolved;
    private Integer totalSubmissions;
    private Double acceptanceRate;
}
