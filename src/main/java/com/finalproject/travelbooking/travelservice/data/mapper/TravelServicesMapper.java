package com.finalproject.travelbooking.travelservice.data.mapper;

import com.finalproject.travelbooking.travelservice.data.entity.FlightEntity;
import com.finalproject.travelbooking.travelservice.data.entity.HotelEntity;
import com.finalproject.travelbooking.travelservice.data.entity.TourEntity;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.FlightResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.HotelResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.TourResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceResponseDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", subclassExhaustiveStrategy = SubclassExhaustiveStrategy.RUNTIME_EXCEPTION)
public interface TravelServicesMapper {

    @SubclassMapping(source = FlightEntity.class, target = FlightResponseDto.class)
    @SubclassMapping(source = HotelEntity.class, target = HotelResponseDto.class)
    @SubclassMapping(source = TourEntity.class, target = TourResponseDto.class)
    TravelServiceResponseDto toDto(TravelServiceEntity entity);

    FlightResponseDto toDto(FlightEntity entity);

    HotelResponseDto toDto(HotelEntity entity);

    TourResponseDto toDto(TourEntity entity);

    @EnumMapping(nameTransformationStrategy = MappingConstants.CASE_TRANSFORMATION, configuration = "lower")
    String mapType(TravelServiceEntity.Type type);

    double THRESHOLD = 0.8;

    @AfterMapping
    default void isOnDemand(@MappingTarget TravelServiceResponseDto dto, TravelServiceEntity entity) {
        int bookedSlots = entity.getCapacity() - entity.getRemainingSlots();
        dto.setOnDemand((double) bookedSlots / entity.getCapacity() >= THRESHOLD);
    }
}