package com.logistic.tracking_service.query.repository;

import com.logistic.tracking_service.common.TrackingStatus;
import com.logistic.tracking_service.query.entity.TrackingView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrackingViewRepository extends JpaRepository<TrackingView, String> {

    Optional<TrackingView> findByPackageId(String packageId);

    List<TrackingView> findByStatus(TrackingStatus status);
}