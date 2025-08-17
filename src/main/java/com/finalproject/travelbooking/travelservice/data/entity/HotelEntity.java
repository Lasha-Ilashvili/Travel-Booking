package com.finalproject.travelbooking.travelservice.data.entity;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "hotels")
@SuperBuilder
@NoArgsConstructor
@Getter
@Setter
public class HotelEntity extends TravelServiceEntity {

    @Column(name = "hotel_name", nullable = false)
    private String hotelName;

    @Column(nullable = false)
    private Integer stars;
}