package com.logistic.tracking_service.dto;

import com.logistic.tracking_service.common.EventType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingHistoryDto {
    private Long id;
    private String trackingId;
    private EventType eventType;
    private String location;
    private LocalDateTime eventTime;
    private String notes;
}