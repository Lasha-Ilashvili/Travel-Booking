package com.finalproject.travelbooking.travelservice.data.mapper;

import com.finalproject.travelbooking.travelservice.data.entity.FlightEntity;
import com.finalproject.travelbooking.travelservice.data.entity.HotelEntity;
import com.finalproject.travelbooking.travelservice.data.entity.TourEntity;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.FlightDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.HotelDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.TourDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsResponseDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", subclassExhaustiveStrategy = SubclassExhaustiveStrategy.RUNTIME_EXCEPTION)
public interface TravelServiceDetailsMapper {

    @SubclassMapping(source = FlightEntity.class, target = FlightDetailsResponseDto.class)
    @SubclassMapping(source = HotelEntity.class, target = HotelDetailsResponseDto.class)
    @SubclassMapping(source = TourEntity.class, target = TourDetailsResponseDto.class)
    TravelServiceDetailsResponseDto toDto(TravelServiceEntity entity);

    FlightDetailsResponseDto toDto(FlightEntity entity);

    HotelDetailsResponseDto toDto(HotelEntity entity);

    TourDetailsResponseDto toDto(TourEntity entity);

    @EnumMapping(nameTransformationStrategy = MappingConstants.CASE_TRANSFORMATION, configuration = "lower")
    String mapType(TravelServiceEntity.Type type);
}