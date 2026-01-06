package com.logistic.tracking_service.controller;

import com.logistic.tracking_service.command.CompleteTrackingCommand;
import com.logistic.tracking_service.command.command.*;
import com.logistic.tracking_service.dto.CreateTrackingRequestDto;
import com.logistic.tracking_service.dto.UpdateLocationRequestDto;
import com.logistic.tracking_service.service.TrackingCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/tracking/commands")
@RequiredArgsConstructor
public class TrackingCommandController {

    private final TrackingCommandService trackingCommandService;

    @PostMapping
    public ResponseEntity<String> createTracking(@RequestBody CreateTrackingRequestDto request) {
        String trackingId = UUID.randomUUID().toString();
        CreateTrackingCommand command = new CreateTrackingCommand(
                trackingId,
                request.getPackageId(),
                request.getInitialLocation(),
                request.getDescription());
        trackingCommandService.createTracking(command);
        return ResponseEntity.ok(trackingId);
    }

    @PutMapping("/{trackingId}/start")
    public ResponseEntity<Void> startTracking(@PathVariable String trackingId) {
        StartTrackingCommand command = new StartTrackingCommand(trackingId, LocalDateTime.now());
        trackingCommandService.startTracking(command);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{trackingId}/location")
    public ResponseEntity<Void> updateLocation(@PathVariable String trackingId,
            @RequestBody UpdateLocationRequestDto request) {
        UpdateLocationCommand command = new UpdateLocationCommand(
                trackingId,
                request.getNewLocation(),
                request.getTimestamp(),
                request.getNotes());
        trackingCommandService.updateLocation(command);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{trackingId}/complete")
    public ResponseEntity<Void> completeTracking(@PathVariable String trackingId) {
        CompleteTrackingCommand command = new CompleteTrackingCommand(trackingId, null, LocalDateTime.now());
        trackingCommandService.completeTracking(command);
        return ResponseEntity.ok().build();
    }
}