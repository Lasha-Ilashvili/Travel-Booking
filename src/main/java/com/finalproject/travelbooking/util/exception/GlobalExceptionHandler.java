package com.finalproject.travelbooking.util.exception;

import jakarta.validation.ConstraintViolationException;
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
import java.nio.file.AccessDeniedException;
import java.sql.SQLException;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TravelBookingException.class)
    public ResponseEntity<Entry<String, String>> handleTravelBookingException(TravelBookingException ex) {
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
    public ResponseEntity<Entry<String, String>> handleBadRequest(Exception ex) {
        String message = switch (ex) {
            case MethodArgumentNotValidException validationEx -> extractValidationErrors(validationEx);

            case ConstraintViolationException constraintEx -> extractConstraintViolations(constraintEx);

            case HandlerMethodValidationException handlerValidationEx ->
                    extractHandlerMethodValidationErrors(handlerValidationEx);

            case BindException bindEx -> bindEx.getFieldErrors().stream()
                    .map(FieldError::getDefaultMessage)
                    .collect(Collectors.joining(", "));

            case MissingServletRequestParameterException missingParam ->
                    String.format("Required parameter '%s' is missing", missingParam.getParameterName());

            case MethodArgumentTypeMismatchException typeMismatch -> {
                Class<?> requiredType = typeMismatch.getRequiredType();
                String typeName = requiredType != null ? requiredType.getSimpleName() : "unknown";
                yield String.format("Invalid value '%s' for parameter '%s'. Expected type: %s",
                        typeMismatch.getValue(), typeMismatch.getName(), typeName);
            }

            case HttpMessageNotReadableException ignored -> "Malformed JSON request";

            case IllegalArgumentException illegalArg -> illegalArg.getMessage();

            default -> "Bad request";
        };

        return createErrorResponse(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class, EmptyResultDataAccessException.class})
    public ResponseEntity<Entry<String, String>> handleNotFound(Exception ex) {
        String message = switch (ex) {
            case NoHandlerFoundException noHandler ->
                    String.format("Endpoint not found: %s %s", noHandler.getHttpMethod(), noHandler.getRequestURL());

            case NoResourceFoundException noResource ->
                    String.format("Resource not found: %s", noResource.getResourcePath());

            case EmptyResultDataAccessException ignored -> "Requested resource not found";

            default -> "Resource not found";
        };

        return createErrorResponse(HttpStatus.NOT_FOUND, message);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Entry<String, String>> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        String message = String.format("HTTP method '%s' is not supported for this endpoint", ex.getMethod());
        return createErrorResponse(HttpStatus.METHOD_NOT_ALLOWED, message);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Entry<String, String>> handleUnsupportedMediaType() {
        return createErrorResponse(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Unsupported media type");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Entry<String, String>> handleDataIntegrityViolation() {
        return createErrorResponse(HttpStatus.CONFLICT, "Operation conflicts with existing data");
    }

    @ExceptionHandler({TimeoutException.class, ConnectException.class, SocketTimeoutException.class})
    public ResponseEntity<Entry<String, String>> handleServiceUnavailable(Exception ex) {
        String message = switch (ex) {
            case TimeoutException ignored -> "Request timeout. Please try again later.";
            case ConnectException ignored -> "Service temporarily unavailable. Please try again later.";
            case SocketTimeoutException ignored -> "Connection timeout. Please try again later.";
            default -> "Service temporarily unavailable.";
        };

        return createErrorResponse(HttpStatus.SERVICE_UNAVAILABLE, message);
    }

    @ExceptionHandler({AccessDeniedException.class, SecurityException.class})
    public ResponseEntity<Entry<String, String>> handleForbidden() {
        return createErrorResponse(HttpStatus.FORBIDDEN, "Access denied");
    }

    @ExceptionHandler({DataAccessException.class, SQLException.class, NullPointerException.class, RuntimeException.class})
    public ResponseEntity<Entry<String, String>> handleInternalServerError(Exception ex) {
        String message = switch (ex) {
            case DataAccessException ignored -> "Database operation failed. Please try again later.";

            case SQLException ignored -> "Database operation failed. Please try again later.";

            case NullPointerException ignored -> "An internal error occurred. Please try again later.";

            default -> "An unexpected error occurred. Please try again later.";
        };

        return createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, message);
    }

    private static ResponseEntity<Entry<String, String>> createErrorResponse(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new SimpleEntry<>("message", message));
    }

    private static String extractValidationErrors(MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().stream()
                .map(error -> String.format("%s: %s", error.getField(), error.getDefaultMessage()))
                .collect(Collectors.joining(", "));
    }

    private static String extractConstraintViolations(ConstraintViolationException ex) {
        return ex.getConstraintViolations().stream()
                .map(violation -> String.format("%s: %s",
                        violation.getPropertyPath().toString(),
                        violation.getMessage()))
                .collect(Collectors.joining(", "));
    }

    private static String extractHandlerMethodValidationErrors(HandlerMethodValidationException ex) {
        return ex.getAllErrors().stream()
                .map(error -> {
                    if (error instanceof FieldError fe) {
                        return fe.getField() + ": " + fe.getDefaultMessage();
                    }
                    return error.getDefaultMessage();
                })
                .collect(Collectors.joining(", "));
    }
}