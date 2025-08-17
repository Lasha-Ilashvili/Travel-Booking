package com.finalproject.travelbooking.travelservice.data.mapper.response.details;

import com.finalproject.travelbooking.travelservice.data.entity.FlightEntity;
import com.finalproject.travelbooking.travelservice.data.entity.HotelEntity;
import com.finalproject.travelbooking.travelservice.data.entity.TourEntity;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.FlightDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.HotelDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.TourDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", subclassExhaustiveStrategy = SubclassExhaustiveStrategy.RUNTIME_EXCEPTION)
public interface TravelServiceDetailsMapper {

    @SubclassMapping(source = FlightEntity.class, target = FlightDetailsDto.class)
    @SubclassMapping(source = HotelEntity.class, target = HotelDetailsDto.class)
    @SubclassMapping(source = TourEntity.class, target = TourDetailsDto.class)
    TravelServiceDetailsDto toDto(TravelServiceEntity entity);

    FlightDetailsDto toDto(FlightEntity entity);

    HotelDetailsDto toDto(HotelEntity entity);

    TourDetailsDto toDto(TourEntity entity);

    @EnumMapping(nameTransformationStrategy = MappingConstants.CASE_TRANSFORMATION, configuration = "lower")
    String mapType(TravelServiceEntity.Type type);
}