package com.finalproject.travelbooking.travelservice.domain.dto.response.list;

import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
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
public class TourDto extends TravelServiceDto {
    private String guideName;
    private String language;
}