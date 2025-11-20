package com.collegeconnect.dto;

import com.collegeconnect.model.ItemCategory;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreItemRequest {
    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @NotNull
    private ItemCategory category;

    @NotNull
    @Min(1)
    private Integer price;

    @NotNull
    @Min(0)
    private Integer stock;

    private String imageUrl;

    @Builder.Default
    private Boolean isActive = true;

    @Builder.Default
    private Boolean requiresApproval = false;

    private Integer cooldownHours;
    private String metadata;
}