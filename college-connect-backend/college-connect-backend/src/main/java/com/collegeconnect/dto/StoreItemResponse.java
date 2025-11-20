package com.collegeconnect.dto;

import com.collegeconnect.model.ItemCategory;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreItemResponse {
    private Long id;
    private String name;
    private String description;
    private ItemCategory category;
    private Integer price;
    private Integer stock;
    private String imageUrl;
    private Boolean isActive;
    private Boolean requiresApproval;
    private Integer cooldownHours;
    private String metadata;
}