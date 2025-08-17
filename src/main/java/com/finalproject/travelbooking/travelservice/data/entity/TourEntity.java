package com.finalproject.travelbooking.travelservice.data.entity;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "tours")
@SuperBuilder
@NoArgsConstructor
@Getter
@Setter
public class TourEntity extends TravelServiceEntity {

    @Column(name = "guide_name", nullable = false)
    private String guideName;

    @Column(nullable = false)
    private String language;

    @Column(name = "group_size", nullable = false)
    private Integer groupSize;
}