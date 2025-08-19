package com.finalproject.travelbooking.util.validation.annotation.booking;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

class ValidBookingStatusImpl implements ConstraintValidator<ValidBookingStatus, String> {

    @Override
    public boolean isValid(final String value, final ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) return true;

        return Arrays.stream(BookingEntity.Status.values())
                .anyMatch(type -> type.name().equalsIgnoreCase(value));
    }
}