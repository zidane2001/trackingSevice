package com.logistic.tracking_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateLocationRequestDto {
    private String newLocation;
    private LocalDateTime timestamp;
    private String notes;
}