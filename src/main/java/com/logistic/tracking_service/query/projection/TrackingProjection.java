package com.logistic.tracking_service.query.projection;

import com.logistic.tracking_service.common.EventType;
import com.logistic.tracking_service.common.TrackingStatus;
import com.logistic.tracking_service.event.*;
import com.logistic.tracking_service.query.query.*;
import com.logistic.tracking_service.query.entity.TrackingHistoryView;
import com.logistic.tracking_service.query.entity.TrackingView;
import com.logistic.tracking_service.query.repository.TrackingHistoryRepository;
import com.logistic.tracking_service.query.repository.TrackingViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class TrackingProjection {

    private final TrackingViewRepository trackingViewRepository;
    private final TrackingHistoryRepository trackingHistoryRepository;

    // ============================================
    // EVENT HANDLERS (met à jour le Read Model)
    // ============================================

    @EventHandler
    public void on(TrackingCreatedEvent event) {
        log.info("Projection: Handling TrackingCreatedEvent for {}", event.getTrackingId());

        // Créer la vue principale
        TrackingView trackingView = TrackingView.builder()
                .trackingId(event.getTrackingId())
                .packageId(event.getPackageId())
                .description(event.getDescription())
                .currentLocation(event.getInitialLocation())
                .status(TrackingStatus.CREATED)
                .build();

        trackingViewRepository.save(trackingView);

        // Ajouter à l'historique
        TrackingHistoryView history = TrackingHistoryView.builder()
                .trackingId(event.getTrackingId())
                .eventType(EventType.TRACKING_CREATED)
                .location(event.getInitialLocation())
                .eventTime(java.time.LocalDateTime.now())
                .notes("Tracking créé: " + event.getDescription())
                .build();

        trackingHistoryRepository.save(history);
    }

    @EventHandler
    public void on(TrackingStartedEvent event) {
        log.info("Projection: Handling TrackingStartedEvent for {}", event.getTrackingId());

        // Mettre à jour la vue principale
        trackingViewRepository.findById(event.getTrackingId()).ifPresent(view -> {
            view.setStatus(TrackingStatus.IN_PROGRESS);
            view.setStartTime(event.getStartTime());
            view.setLastUpdateTime(event.getStartTime());
            trackingViewRepository.save(view);
        });

        // Ajouter à l'historique
        TrackingHistoryView history = TrackingHistoryView.builder()
                .trackingId(event.getTrackingId())
                .eventType(EventType.TRACKING_STARTED)
                .eventTime(event.getStartTime())
                .notes("Tracking démarré")
                .build();

        trackingHistoryRepository.save(history);
    }

    @EventHandler
    public void on(LocationUpdatedEvent event) {
        log.info("Projection: Handling LocationUpdatedEvent for {}", event.getTrackingId());

        // Mettre à jour la vue principale
        trackingViewRepository.findById(event.getTrackingId()).ifPresent(view -> {
            view.setCurrentLocation(event.getNewLocation());
            view.setLastUpdateTime(event.getTimestamp());
            trackingViewRepository.save(view);
        });

        // Ajouter à l'historique
        TrackingHistoryView history = TrackingHistoryView.builder()
                .trackingId(event.getTrackingId())
                .eventType(EventType.LOCATION_UPDATED)
                .location(event.getNewLocation())
                .eventTime(event.getTimestamp())
                .notes(event.getNotes())
                .build();

        trackingHistoryRepository.save(history);
    }

    @EventHandler
    public void on(TrackingCompletedEvent event) {
        log.info("Projection: Handling TrackingCompletedEvent for {}", event.getTrackingId());

        // Mettre à jour la vue principale
        trackingViewRepository.findById(event.getTrackingId()).ifPresent(view -> {
            view.setStatus(TrackingStatus.COMPLETED);
            view.setCurrentLocation(event.getFinalLocation());
            view.setCompletedAt(event.getCompletedAt());
            view.setLastUpdateTime(event.getCompletedAt());
            trackingViewRepository.save(view);
        });

        // Ajouter à l'historique
        TrackingHistoryView history = TrackingHistoryView.builder()
                .trackingId(event.getTrackingId())
                .eventType(EventType.TRACKING_COMPLETED)
                .location(event.getFinalLocation())
                .eventTime(event.getCompletedAt())
                .notes("Tracking complété")
                .build();

        trackingHistoryRepository.save(history);
    }

    // ============================================
    // QUERY HANDLERS (répond aux queries)
    // ============================================

    @QueryHandler
    public TrackingView handle(GetTrackingByIdQuery query) {
        log.info("Query: Handling GetTrackingByIdQuery for {}", query.getTrackingId());
        return trackingViewRepository.findById(query.getTrackingId())
                .orElseThrow(() -> new RuntimeException("Tracking not found: " + query.getTrackingId()));
    }

    @QueryHandler
    public TrackingView handle(GetTrackingByPackageQuery query) {
        log.info("Query: Handling GetTrackingByPackageQuery for package {}", query.getPackageId());
        return trackingViewRepository.findByPackageId(query.getPackageId())
                .orElseThrow(() -> new RuntimeException("Tracking not found for package: " + query.getPackageId()));
    }

    @QueryHandler
    public List<TrackingHistoryView> handle(GetTrackingHistoryQuery query) {
        log.info("Query: Handling GetTrackingHistoryQuery for {}", query.getTrackingId());
        return trackingHistoryRepository.findByTrackingIdOrderByEventTimeAsc(query.getTrackingId());
    }

    @QueryHandler
    public List<TrackingView> handle(GetAllTrackingsQuery query) {
        log.info("Query: Handling GetAllTrackingsQuery");

        if (query.getStatus() != null) {
            TrackingStatus status = TrackingStatus.valueOf(query.getStatus());
            return trackingViewRepository.findByStatus(status);
        }

        if (query.getPackageId() != null) {
            return trackingViewRepository.findByPackageId(query.getPackageId())
                    .map(List::of)
                    .orElse(List.of());
        }

        return trackingViewRepository.findAll();
    }
}