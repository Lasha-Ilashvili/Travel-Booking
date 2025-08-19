package com.finalproject.travelbooking.util.validation.annotation.travelservice;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

class ValidTravelServiceTypeImpl implements ConstraintValidator<ValidTravelServiceType, String> {

    @Override
    public boolean isValid(final String value, final ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) return true;

        return Arrays.stream(TravelServiceEntity.Type.values())
                .anyMatch(type -> type.name().equalsIgnoreCase(value));
    }
}