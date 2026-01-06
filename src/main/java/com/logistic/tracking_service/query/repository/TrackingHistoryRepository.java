package com.logistic.tracking_service.query.repository;

import com.logistic.tracking_service.query.entity.TrackingHistoryView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackingHistoryRepository extends JpaRepository<TrackingHistoryView, Long> {

    List<TrackingHistoryView> findByTrackingIdOrderByEventTimeAsc(String trackingId);
}