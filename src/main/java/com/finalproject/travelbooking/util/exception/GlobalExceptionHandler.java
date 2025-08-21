package com.finalproject.travelbooking.util.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.sql.SQLException;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static java.lang.String.format;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TravelBookingException.class)
    public ResponseEntity<Entry<String, String>> handleTravelBookingException(final TravelBookingException ex) {
        return createErrorResponse(ex.getHttpStatus(), ex.getMessage());
    }

    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            ConstraintViolationException.class,
            HandlerMethodValidationException.class,
            BindException.class,
            MissingServletRequestParameterException.class,
            MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<Entry<String, String>> handleBadRequest(final Exception ex) {
        final String message = switch (ex) {
            case MethodArgumentNotValidException validationEx -> extractValidationErrors(validationEx);

            case ConstraintViolationException constraintEx -> extractConstraintViolations(constraintEx);

            case HandlerMethodValidationException handlerValidationEx ->
                    extractHandlerMethodValidationErrors(handlerValidationEx);

            case BindException bindEx -> bindEx.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .collect(Collectors.joining(", "));

            case MissingServletRequestParameterException missingParam ->
                    format(REQUIRED_PARAMETER_MISSING, missingParam.getParameterName());

            case MethodArgumentTypeMismatchException typeMismatch -> {
                Class<?> requiredType = typeMismatch.getRequiredType();
                String typeName = requiredType != null ? requiredType.getSimpleName() : "unknown";
                yield format(INVALID_PARAMETER_VALUE,
                        typeMismatch.getValue(), typeMismatch.getName(), typeName);
            }

            case HttpMessageNotReadableException ignored -> MALFORMED_JSON_REQUEST;

            case IllegalArgumentException illegalArg -> illegalArg.getMessage();

            default -> BAD_REQUEST;
        };

        return createErrorResponse(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class, EmptyResultDataAccessException.class})
    public ResponseEntity<Entry<String, String>> handleNotFound(final Exception ex) {
        final String message = switch (ex) {
            case NoHandlerFoundException noHandler ->
                    format(ENDPOINT_NOT_FOUND, noHandler.getHttpMethod(), noHandler.getRequestURL());

            case NoResourceFoundException noResource -> format(RESOURCE_NOT_FOUND_ARG, noResource.getResourcePath());

            default -> RESOURCE_NOT_FOUND;
        };

        return createErrorResponse(HttpStatus.NOT_FOUND, message);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Entry<String, String>> handleMethodNotSupported(final HttpRequestMethodNotSupportedException ex) {
        final String message = format(METHOD_NOT_SUPPORTED, ex.getMethod());
        return createErrorResponse(HttpStatus.METHOD_NOT_ALLOWED, message);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Entry<String, String>> handleUnsupportedMediaType() {
        return createErrorResponse(HttpStatus.UNSUPPORTED_MEDIA_TYPE, UNSUPPORTED_MEDIA_TYPE);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Entry<String, String>> handleDataIntegrityViolation() {
        return createErrorResponse(HttpStatus.CONFLICT, DATA_INTEGRITY_VIOLATION);
    }

    @ExceptionHandler({TimeoutException.class, ConnectException.class, SocketTimeoutException.class})
    public ResponseEntity<Entry<String, String>> handleServiceUnavailable(final Exception ex) {
        final String message = switch (ex) {
            case TimeoutException ignored -> REQUEST_TIMEOUT;
            case SocketTimeoutException ignored -> CONNECTION_TIMEOUT;
            default -> SERVICE_UNAVAILABLE;
        };

        return createErrorResponse(HttpStatus.SERVICE_UNAVAILABLE, message);
    }

    @ExceptionHandler({DataAccessException.class, SQLException.class, NullPointerException.class, RuntimeException.class})
    public ResponseEntity<Entry<String, String>> handleInternalServerError(final Exception ex) {
        final String message = switch (ex) {
            case DataAccessException ignored -> DATABASE_OPERATION_FAILED;
            case SQLException ignored -> DATABASE_OPERATION_FAILED;
            case NullPointerException ignored -> INTERNAL_ERROR;
            default -> UNEXPECTED_ERROR;
        };

        return createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, message);
    }

    private static ResponseEntity<Entry<String, String>> createErrorResponse(final HttpStatus status, final String message) {
        return ResponseEntity.status(status).body(new SimpleEntry<>("message", message));
    }

    private static String extractValidationErrors(final MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining(", "));
    }

    private static String extractConstraintViolations(final ConstraintViolationException ex) {
        return ex.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));
    }

    private static String extractHandlerMethodValidationErrors(final HandlerMethodValidationException ex) {
        return ex.getAllErrors().stream()
                .map(MessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining(", "));
    }
}