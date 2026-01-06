package com.logistic.tracking_service.command.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateLocationCommand {
    @TargetAggregateIdentifier
    private String trackingId;
    private String newLocation;
    private LocalDateTime timestamp;
    private String notes;
}