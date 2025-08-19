package com.finalproject.travelbooking.travelservice.domain.dto.response.details.base;

import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@SuperBuilder
public abstract class TravelServiceDetailsResponseDto {
    private Long id;
    private String type;
    private String title;
    private String place;
    private Integer remainingSlots;
    private Set<String> slotDetails;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}