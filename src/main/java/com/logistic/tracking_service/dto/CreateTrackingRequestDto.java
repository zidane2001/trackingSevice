package com.logistic.tracking_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTrackingRequestDto {
    private String packageId;
    private String initialLocation;
    private String description;
}