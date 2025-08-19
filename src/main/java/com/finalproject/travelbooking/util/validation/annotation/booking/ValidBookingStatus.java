package com.finalproject.travelbooking.util.validation.annotation.booking;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.INVALID_BOOKING_STATUS;
import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = ValidBookingStatusImpl.class)
@Target({METHOD, FIELD, PARAMETER})
@Retention(RUNTIME)
public @interface ValidBookingStatus {
    String message() default INVALID_BOOKING_STATUS;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}