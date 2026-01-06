package com.logistic.tracking_service.command.aggregate;

import com.logistic.tracking_service.command.CompleteTrackingCommand;
import com.logistic.tracking_service.command.command.*;
import com.logistic.tracking_service.common.TrackingStatus;
import com.logistic.tracking_service.event.*;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;

@Aggregate
@NoArgsConstructor
@Slf4j
public class TrackingAggregate {

    @AggregateIdentifier
    private String trackingId;

    private TrackingStatus status;
    private LocalDateTime lastUpdateTime;

    @CommandHandler
    public TrackingAggregate(CreateTrackingCommand command) {
        log.info("Handling CreateTrackingCommand for trackingId: {}", command.getTrackingId());

        if (command.getPackageId() == null) {
            throw new IllegalArgumentException("Package ID cannot be null");
        }

        AggregateLifecycle.apply(
                new TrackingCreatedEvent(
                        command.getTrackingId(),
                        command.getPackageId(),
                        command.getInitialLocation(),
                        command.getDescription()));
    }

    @CommandHandler
    public void handle(StartTrackingCommand command) {
        log.info("Handling StartTrackingCommand for trackingId: {}", command.getTrackingId());

        if (this.status != TrackingStatus.CREATED) {
            throw new IllegalStateException("Tracking must be in CREATED state to start");
        }

        LocalDateTime startTime = command.getStartTime() != null ? command.getStartTime() : LocalDateTime.now();

        AggregateLifecycle.apply(
                new TrackingStartedEvent(
                        command.getTrackingId(),
                        startTime));
    }

    @CommandHandler
    public void handle(UpdateLocationCommand command) {
        log.info("Handling UpdateLocationCommand for trackingId: {}", command.getTrackingId());

        if (this.status != TrackingStatus.IN_PROGRESS) {
            throw new IllegalStateException("Can only update location when tracking is in progress");
        }

        LocalDateTime updateTime = command.getTimestamp() != null ? command.getTimestamp() : LocalDateTime.now();

        if (this.lastUpdateTime != null && updateTime.isBefore(this.lastUpdateTime)) {
            throw new IllegalArgumentException("Update timestamp must be after last update time");
        }

        AggregateLifecycle.apply(
                new LocationUpdatedEvent(
                        command.getTrackingId(),
                        command.getNewLocation(),
                        updateTime,
                        command.getNotes()));
    }

    @CommandHandler
    public void handle(CompleteTrackingCommand command) {
        log.info("Handling CompleteTrackingCommand for trackingId: {}", command.getTrackingId());

        if (this.status != TrackingStatus.IN_PROGRESS) {
            throw new IllegalStateException("Can only complete tracking when in progress");
        }

        LocalDateTime completedAt = command.getCompletedAt() != null ? command.getCompletedAt() : LocalDateTime.now();

        if (this.lastUpdateTime != null && completedAt.isBefore(this.lastUpdateTime)) {
            throw new IllegalArgumentException("Completed time must be after last update time");
        }

        AggregateLifecycle.apply(
                new TrackingCompletedEvent(
                        command.getTrackingId(),
                        command.getFinalLocation(),
                        completedAt));
    }

    @EventSourcingHandler
    public void on(TrackingCreatedEvent event) {
        log.info("Applying TrackingCreatedEvent for trackingId: {}", event.getTrackingId());
        this.trackingId = event.getTrackingId();
        this.status = TrackingStatus.CREATED;
    }

    @EventSourcingHandler
    public void on(TrackingStartedEvent event) {
        log.info("Applying TrackingStartedEvent for trackingId: {}", event.getTrackingId());
        this.status = TrackingStatus.IN_PROGRESS;
        this.lastUpdateTime = event.getStartTime();
    }

    @EventSourcingHandler
    public void on(LocationUpdatedEvent event) {
        log.info("Applying LocationUpdatedEvent for trackingId: {}", event.getTrackingId());
        this.lastUpdateTime = event.getTimestamp();
    }

    @EventSourcingHandler
    public void on(TrackingCompletedEvent event) {
        log.info("Applying TrackingCompletedEvent for trackingId: {}", event.getTrackingId());
        this.status = TrackingStatus.COMPLETED;
        this.lastUpdateTime = event.getCompletedAt();
    }

}