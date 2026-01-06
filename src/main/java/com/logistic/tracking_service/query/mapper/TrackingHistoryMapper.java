package com.logistic.tracking_service.query.mapper;

import com.logistic.tracking_service.dto.TrackingHistoryDto;
import com.logistic.tracking_service.query.entity.TrackingHistoryView;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TrackingHistoryMapper {

    TrackingHistoryDto toDto(TrackingHistoryView entity);
}