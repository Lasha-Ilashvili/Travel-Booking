package com.finalproject.travelbooking.util.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class TravelBookingException extends RuntimeException {

    private final HttpStatus httpStatus;

    public TravelBookingException(final HttpStatus httpStatus, final String message) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public static TravelBookingException notFound(final String message) {
        return new TravelBookingException(HttpStatus.NOT_FOUND, message);
    }

    public static TravelBookingException validationError(final String message) {
        return new TravelBookingException(HttpStatus.BAD_REQUEST, message);
    }

    public static TravelBookingException businessError(final String message) {
        return new TravelBookingException(HttpStatus.UNPROCESSABLE_ENTITY, message);
    }

    public static TravelBookingException conflict(final String message) {
        return new TravelBookingException(HttpStatus.CONFLICT, message);
    }

    public static TravelBookingException unauthorized(final String message) {
        return new TravelBookingException(HttpStatus.UNAUTHORIZED, message);
    }

    public static TravelBookingException forbidden(final String message) {
        return new TravelBookingException(HttpStatus.FORBIDDEN, message);
    }
}