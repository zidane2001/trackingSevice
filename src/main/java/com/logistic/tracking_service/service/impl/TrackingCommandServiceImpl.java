package com.logistic.tracking_service.service.impl;

import com.logistic.tracking_service.command.CompleteTrackingCommand;
import com.logistic.tracking_service.command.command.*;
import com.logistic.tracking_service.service.TrackingCommandService;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingCommandServiceImpl implements TrackingCommandService {

    private final CommandGateway commandGateway;

    @Override
    public void createTracking(CreateTrackingCommand command) {
        commandGateway.send(command);
    }

    @Override
    public void startTracking(StartTrackingCommand command) {
        commandGateway.send(command);
    }

    @Override
    public void updateLocation(UpdateLocationCommand command) {
        commandGateway.send(command);
    }

    @Override
    public void completeTracking(CompleteTrackingCommand command) {
        commandGateway.send(command);
    }
}