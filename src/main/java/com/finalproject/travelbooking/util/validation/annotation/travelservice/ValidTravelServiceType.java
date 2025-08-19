package com.finalproject.travelbooking.util.validation.annotation.travelservice;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.INVALID_TRAVEL_SERVICE_TYPE;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = ValidTravelServiceTypeImpl.class)
@Target({METHOD, FIELD, PARAMETER})
@Retention(RUNTIME)
public @interface ValidTravelServiceType {
    String message() default INVALID_TRAVEL_SERVICE_TYPE;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}