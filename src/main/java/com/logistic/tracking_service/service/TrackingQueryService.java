package com.logistic.tracking_service.service;

import com.logistic.tracking_service.dto.TrackingResponseDto;
import com.logistic.tracking_service.dto.TrackingHistoryDto;

import java.util.List;

public interface TrackingQueryService {

    TrackingResponseDto getTrackingById(String trackingId);

    TrackingResponseDto getTrackingByPackageId(String packageId);

    List<TrackingHistoryDto> getTrackingHistory(String trackingId);

    List<TrackingResponseDto> getAllTrackings(String status, String packageId);
}