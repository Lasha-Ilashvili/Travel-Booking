package com.finalproject.travelbooking.travelservice.domain.dto.response.list.base;

import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
public abstract class TravelServiceResponseDto {
    private Long id;
    private String type;
    private String title;
    private String place;
    private boolean isOnDemand;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}