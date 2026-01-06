package com.logistic.tracking_service.query.entity;

import com.logistic.tracking_service.common.TrackingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_view")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingView {

    @Id
    private String trackingId;

    private String packageId;
    private String description;
    private String currentLocation;

    @Enumerated(EnumType.STRING)
    private TrackingStatus status;

    private LocalDateTime startTime;
    private LocalDateTime completedAt;
    private LocalDateTime lastUpdateTime;
}