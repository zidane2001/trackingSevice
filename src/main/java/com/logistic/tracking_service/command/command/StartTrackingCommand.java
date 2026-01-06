package com.logistic.tracking_service.command.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StartTrackingCommand {
    @TargetAggregateIdentifier
    private String trackingId;
    private LocalDateTime startTime;
}