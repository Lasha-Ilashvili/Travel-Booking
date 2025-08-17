package com.finalproject.travelbooking.travelservice.data.mapper.response.list;

import com.finalproject.travelbooking.travelservice.data.entity.FlightEntity;
import com.finalproject.travelbooking.travelservice.data.entity.HotelEntity;
import com.finalproject.travelbooking.travelservice.data.entity.TourEntity;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.FlightDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.HotelDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.TourDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", subclassExhaustiveStrategy = SubclassExhaustiveStrategy.RUNTIME_EXCEPTION)
public interface TravelServiceMapper {

    @SubclassMapping(source = FlightEntity.class, target = FlightDto.class)
    @SubclassMapping(source = HotelEntity.class, target = HotelDto.class)
    @SubclassMapping(source = TourEntity.class, target = TourDto.class)
    @Mapping(target = "isOnDemand", expression = "java(isOnDemand(entity))")
    TravelServiceDto toDto(TravelServiceEntity entity);

    FlightDto toDto(FlightEntity entity);

    HotelDto toDto(HotelEntity entity);

    TourDto toDto(TourEntity entity);

    @EnumMapping(nameTransformationStrategy = MappingConstants.CASE_TRANSFORMATION, configuration = "lower")
    String mapType(TravelServiceEntity.Type type);

    double THRESHOLD = 0.8;

    @AfterMapping
    default void isOnDemand(TravelServiceEntity entity, @MappingTarget TravelServiceDto dto) {
        int bookedSlots = entity.getCapacity() - entity.getRemainingSlots();
        dto.setOnDemand((double) bookedSlots / entity.getCapacity() >= THRESHOLD);
    }
}