package com.logistic.tracking_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackingCompletedEvent {
    private String trackingId;
    private String finalLocation;
    private LocalDateTime completedAt;
}