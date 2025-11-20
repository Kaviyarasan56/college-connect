package com.collegeconnect.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoinTransactionResponse {
    private Long id;
    private String type;
    private Integer amount;
    private Integer balanceAfter;
    private String description;
    private String contestTitle;
    private LocalDateTime createdAt;
}