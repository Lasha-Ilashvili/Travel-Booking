package com.finalproject.travelbooking.travelservice.domain.dto.response.details;

import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsDto;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
public class FlightDetailsDto extends TravelServiceDetailsDto {
    private String airline;
    private String departureAirport;
    private String arrivalAirport;
    private String flightNumber;
    private LocalTime duration;
}