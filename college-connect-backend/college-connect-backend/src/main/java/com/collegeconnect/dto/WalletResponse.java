package com.collegeconnect.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WalletResponse {
    private Long userId;
    private String userName;
    private Integer balance;
    private Integer totalEarned;
    private Integer totalSpent;
}