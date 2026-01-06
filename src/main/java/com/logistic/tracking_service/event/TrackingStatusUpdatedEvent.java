package com.logistic.tracking_service.event;

import com.logistic.tracking_service.common.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackingStatusUpdatedEvent {
    private String trackingId;
    private TrackingStatus newStatus;
    private LocalDateTime updatedAt;
}