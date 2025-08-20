package com.finalproject.travelbooking.booking.data.mapper;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingResponseDto;
import com.finalproject.travelbooking.travelservice.data.mapper.TravelServicesMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {TravelServicesMapper.class})
public interface BookingsMapper {
    BookingResponseDto toBookingResponseDto(BookingEntity entity);
}