package com.finalproject.travelbooking.util.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class TravelBookingException extends RuntimeException {

    private final HttpStatus httpStatus;

    public TravelBookingException(HttpStatus httpStatus, String message) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public static TravelBookingException notFound(String message) {
        return new TravelBookingException(HttpStatus.NOT_FOUND, message);
    }

    public static TravelBookingException validationError(String message) {
        return new TravelBookingException(HttpStatus.BAD_REQUEST, message);
    }

    public static TravelBookingException businessError(String message) {
        return new TravelBookingException(HttpStatus.UNPROCESSABLE_ENTITY, message);
    }

    public static TravelBookingException conflict(String message) {
        return new TravelBookingException(HttpStatus.CONFLICT, message);
    }

    public static TravelBookingException unauthorized(String message) {
        return new TravelBookingException(HttpStatus.UNAUTHORIZED, message);
    }

    public static TravelBookingException forbidden(String message) {
        return new TravelBookingException(HttpStatus.FORBIDDEN, message);
    }
}