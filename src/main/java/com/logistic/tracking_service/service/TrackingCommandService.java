package com.logistic.tracking_service.service;

import com.logistic.tracking_service.command.CompleteTrackingCommand;
import com.logistic.tracking_service.command.command.*;

public interface TrackingCommandService {

    void createTracking(CreateTrackingCommand command);

    void startTracking(StartTrackingCommand command);

    void updateLocation(UpdateLocationCommand command);

    void completeTracking(CompleteTrackingCommand command);
}