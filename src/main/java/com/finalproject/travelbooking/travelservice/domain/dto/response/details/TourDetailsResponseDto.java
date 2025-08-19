package com.finalproject.travelbooking.travelservice.domain.dto.response.details;

import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsResponseDto;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
public class TourDetailsResponseDto extends TravelServiceDetailsResponseDto {
    private String guideName;
    private String language;
}