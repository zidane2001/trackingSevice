package com.logistic.tracking_service.mapper;

import com.logistic.tracking_service.command.command.CreateTrackingCommand;
import com.logistic.tracking_service.dto.CreateTrackingRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TrackingCommandMapper {

    @Mapping(target = "trackingId", ignore = true)
    CreateTrackingCommand toCommand(CreateTrackingRequestDto dto);
}