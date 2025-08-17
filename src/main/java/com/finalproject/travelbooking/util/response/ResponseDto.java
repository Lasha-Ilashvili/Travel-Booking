package com.finalproject.travelbooking.util.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.finalproject.travelbooking.util.exception.ErrorType;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ResponseDto<T>(T result, ErrorResponse error) {

    public static <T> ResponseDto<T> success(final T result) {
        return new ResponseDto<>(result, null);
    }

    public static <T> ResponseDto<T> error(final ErrorResponse error) {
        return new ResponseDto<>(null, error);
    }

    public record ErrorResponse(ErrorType type, String message) {

        public static ErrorResponse of(ErrorType type, String message) {
            return new ErrorResponse(type, message);
        }
    }
}
