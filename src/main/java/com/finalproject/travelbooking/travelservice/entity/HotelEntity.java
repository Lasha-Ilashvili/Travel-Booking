package com.finalproject.travelbooking.travelservice.entity;

import com.finalproject.travelbooking.travelservice.entity.base.TravelServiceEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hotels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotelEntity extends TravelServiceEntity {

    @Column(name = "hotel_name", nullable = false)
    private String hotelName;

    @Column(nullable = false)
    private Integer stars;
}
