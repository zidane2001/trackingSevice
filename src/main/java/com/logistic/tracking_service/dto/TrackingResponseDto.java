package com.logistic.tracking_service.dto;

import com.logistic.tracking_service.common.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingResponseDto {
    private String trackingId;
    private String packageId;
    private String description;
    private String currentLocation;
    private TrackingStatus status;
    private LocalDateTime startTime;
    private LocalDateTime completedAt;
    private LocalDateTime lastUpdateTime;
}