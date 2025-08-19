package com.finalproject.travelbooking.booking.data.mapper;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingCreationResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingCreationMapper {

    @Mapping(target = "userId", source = "user.uid")
    @Mapping(target = "serviceId", source = "travelService.id")
    BookingCreationResponseDto toBookingCreationDto(BookingEntity bookingEntity);
}