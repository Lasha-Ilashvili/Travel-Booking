package com.finalproject.travelbooking.travelservice.domain.dto.response.list;

import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
public class FlightDto extends TravelServiceDto {
    private String airline;
    private String departureAirport;
    private String arrivalAirport;
    private LocalTime duration;
}