package com.finalproject.travelbooking.booking.domain.dto.response;

import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceResponseDto;

import java.time.LocalDateTime;

public record BookingResponseDto(
        Long id,
        TravelServiceResponseDto travelService,
        String slotDetail,
        LocalDateTime bookingTime,
        String status
) {
}