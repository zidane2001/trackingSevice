package com.logistic.tracking_service.command.command;

import com.logistic.tracking_service.common.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTrackingStatusCommand {
    @TargetAggregateIdentifier
    private String trackingId;
    private TrackingStatus newStatus;
    private LocalDateTime updatedAt;
}