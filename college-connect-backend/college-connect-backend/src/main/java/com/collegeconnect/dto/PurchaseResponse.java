package com.collegeconnect.dto;

import com.collegeconnect.model.PurchaseStatus;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseResponse {
    private Long id;
    private Long itemId;
    private String itemName;
    private String itemCategory;
    private Integer quantity;
    private Integer totalPrice;
    private PurchaseStatus status;
    private LocalDateTime purchasedAt;
    private LocalDateTime approvedAt;
    private String approvedByName;
    private String rejectionReason;
    private String redemptionCode;
    private LocalDateTime expiresAt;
    private LocalDateTime usedAt;
}