package com.logistic.tracking_service.query.mapper;

import com.logistic.tracking_service.dto.TrackingResponseDto;
import com.logistic.tracking_service.query.entity.TrackingView;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TrackingViewMapper {

    TrackingResponseDto toDto(TrackingView entity);
}