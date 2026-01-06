package com.logistic.tracking_service.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompleteTrackingCommand {
    @TargetAggregateIdentifier
    private String trackingId;
    private String finalLocation;
    private LocalDateTime completedAt;
}