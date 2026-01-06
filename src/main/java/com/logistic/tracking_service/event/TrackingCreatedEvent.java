package com.logistic.tracking_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackingCreatedEvent {
    private String trackingId;
    private String packageId;
    private String initialLocation;
    private String description;
}