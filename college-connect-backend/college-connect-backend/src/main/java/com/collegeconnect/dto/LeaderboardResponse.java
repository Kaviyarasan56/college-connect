package com.collegeconnect.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardResponse {
    private Long userId;
    private String userName;
    private String department;
    private Integer totalCoins;
}