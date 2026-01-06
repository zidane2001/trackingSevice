package com.logistic.tracking_service.command.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTrackingCommand {
    @TargetAggregateIdentifier
    private String trackingId;
    private String packageId;
    private String initialLocation;
    private String description;
}