package com.logistic.tracking_service.controller;

import com.logistic.tracking_service.dto.TrackingResponseDto;
import com.logistic.tracking_service.dto.TrackingHistoryDto;
import com.logistic.tracking_service.service.TrackingQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking/queries")
@RequiredArgsConstructor
public class TrackingQueryController {

    private final TrackingQueryService trackingQueryService;

    @GetMapping("/{trackingId}")
    public ResponseEntity<TrackingResponseDto> getTrackingById(@PathVariable String trackingId) {
        TrackingResponseDto response = trackingQueryService.getTrackingById(trackingId);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/package/{packageId}")
    public ResponseEntity<TrackingResponseDto> getTrackingByPackage(@PathVariable String packageId) {
        TrackingResponseDto response = trackingQueryService.getTrackingByPackageId(packageId);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{trackingId}/history")
    public ResponseEntity<List<TrackingHistoryDto>> getTrackingHistory(@PathVariable String trackingId) {
        List<TrackingHistoryDto> response = trackingQueryService.getTrackingHistory(trackingId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TrackingResponseDto>> getAllTrackings(@RequestParam(required = false) String status,
            @RequestParam(required = false) String packageId) {
        List<TrackingResponseDto> response = trackingQueryService.getAllTrackings(status, packageId);
        return ResponseEntity.ok(response);
    }
}