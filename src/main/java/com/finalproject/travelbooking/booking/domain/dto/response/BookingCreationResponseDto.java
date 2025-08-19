package com.finalproject.travelbooking.booking.domain.dto.response;

import java.time.LocalDateTime;

public record BookingCreationResponseDto(
        Long id,
        String userId,
        Long serviceId,
        String slotDetail,
        LocalDateTime bookingTime,
        String status
) {
}