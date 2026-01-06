package com.logistic.tracking_service.service.impl;

import com.logistic.tracking_service.common.TrackingStatus;
import com.logistic.tracking_service.dto.TrackingResponseDto;
import com.logistic.tracking_service.dto.TrackingHistoryDto;
import com.logistic.tracking_service.query.mapper.TrackingHistoryMapper;
import com.logistic.tracking_service.query.mapper.TrackingViewMapper;
import com.logistic.tracking_service.query.repository.TrackingHistoryRepository;
import com.logistic.tracking_service.query.repository.TrackingViewRepository;
import com.logistic.tracking_service.service.TrackingQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackingQueryServiceImpl implements TrackingQueryService {

    private final TrackingViewRepository trackingViewRepository;
    private final TrackingHistoryRepository trackingHistoryRepository;
    private final TrackingViewMapper trackingViewMapper;
    private final TrackingHistoryMapper trackingHistoryMapper;

    @Override
    public TrackingResponseDto getTrackingById(String trackingId) {
        return trackingViewRepository.findById(trackingId)
                .map(trackingViewMapper::toDto)
                .orElse(null);
    }

    @Override
    public TrackingResponseDto getTrackingByPackageId(String packageId) {
        return trackingViewRepository.findByPackageId(packageId)
                .map(trackingViewMapper::toDto)
                .orElse(null);
    }

    @Override
    public List<TrackingHistoryDto> getTrackingHistory(String trackingId) {
        return trackingHistoryRepository.findByTrackingIdOrderByEventTimeAsc(trackingId)
                .stream()
                .map(trackingHistoryMapper::toDto)
                .toList();
    }

    @Override
    public List<TrackingResponseDto> getAllTrackings(String status, String packageId) {
        List<com.logistic.tracking_service.query.entity.TrackingView> views;

        if (StringUtils.hasText(status)) {
            try {
                TrackingStatus trackingStatus = TrackingStatus.valueOf(status.toUpperCase());
                views = trackingViewRepository.findByStatus(trackingStatus);
            } catch (IllegalArgumentException e) {

                return List.of();
            }
        } else {
            views = trackingViewRepository.findAll();
        }

        if (StringUtils.hasText(packageId)) {
            views = views.stream()
                    .filter(view -> packageId.equals(view.getPackageId()))
                    .toList();
        }

        return views.stream()
                .map(trackingViewMapper::toDto)
                .toList();
    }
}