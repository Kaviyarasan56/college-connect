package com.collegeconnect.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseApprovalRequest {
    @NotNull
    private Boolean approved;
    private String rejectionReason;
}