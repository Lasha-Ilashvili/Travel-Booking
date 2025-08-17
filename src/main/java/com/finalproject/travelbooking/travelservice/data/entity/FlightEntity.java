package com.finalproject.travelbooking.travelservice.data.entity;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FlightEntity extends TravelServiceEntity {

    @Column(nullable = false)
    private String airline;

    @Column(name = "departure_airport", nullable = false)
    private String departureAirport;

    @Column(name = "arrival_airport", nullable = false)
    private String arrivalAirport;

    @Column(name = "flight_number", nullable = false)
    private String flightNumber;

    @Column(nullable = false)
    private Long duration;
}