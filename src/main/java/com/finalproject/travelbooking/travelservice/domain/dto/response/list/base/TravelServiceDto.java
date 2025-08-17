package com.finalproject.travelbooking.travelservice.domain.dto.response.list.base;

import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@SuperBuilder
public abstract class TravelServiceDto {
    private Long id;
    private String type;
    private String title;
    private String place;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}