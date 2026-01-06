package com.logistic.tracking_service.query.entity;

import com.logistic.tracking_service.common.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingHistoryView {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trackingId;

    @Enumerated(EnumType.STRING)
    private EventType eventType;

    private String location;
    private LocalDateTime eventTime;
    private String notes;
}