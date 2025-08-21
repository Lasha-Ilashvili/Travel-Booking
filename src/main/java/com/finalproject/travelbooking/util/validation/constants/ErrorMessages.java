package com.finalproject.travelbooking.util.validation.constants;

import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.*;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    private static final String AND = " and ";

    public static final String UID_REQUIRED = "UID is required";
    public static final String UID_INVALID = "UID must be a numeric string between " + UID_SIZE_MIN + AND + UID_SIZE_MAX + " digits";

    public static final String FIRST_NAME_REQUIRED = "First name is required";
    public static final String LAST_NAME_REQUIRED = "Last name is required";

    public static final String USERNAME_REQUIRED = "Username is required";
    public static final String USERNAME_INVALID = "Username must be between " + USERNAME_SIZE_MIN + AND + USERNAME_SIZE_MAX + " characters and can only contain letters, numbers, underscores and hyphens";
    public static final String NAME_INVALID = "Name must be between " + NAME_SIZE_MIN + AND + NAME_SIZE_MAX + " characters and can only contain letters, spaces and hyphens";

    public static final String EMAIL_REQUIRED = "Email is required";
    public static final String EMAIL_INVALID = "Invalid email format";

    public static final String MOBILE_REQUIRED = "Mobile number is required";
    public static final String MOBILE_INVALID = "Invalid mobile number format. Can include +, digits, spaces, and dashes";

    public static final String SLOT_DETAIL_REQUIRED = "Slot detail is required for this travel service type";

    public static final String DUPLICATE_DATA_DETECTED = "Duplicate data detected";
    public static final String UID_EXISTS = "UID already registered";
    public static final String EMAIL_EXISTS = "Email already registered";
    public static final String USERNAME_EXISTS = "Username already exists";
    public static final String MOBILE_EXISTS = "Mobile number already registered";
    public static final String BOOKING_NOT_PENDING = "Booking is already canceled/completed";
    public static final String BOOKING_NOT_PENDING_ARG = "Booking is already %s";
    public static final String AFTER_CANCELLATION_DATE_ARG = "Booking cancellation is no longer allowed for '%s' service";
    public static final String AFTER_CANCELLATION_DATE = "Booking cancellation is no longer allowed for this service";

    public static final String NO_UPDATE_DATA = "No update data provided";
    public static final String ACCESS_DENIED = "Access denied";
    public static final String INVALID_REQUEST = "Invalid request data";
    public static final String BAD_REQUEST = "Bad request";
    public static final String MALFORMED_JSON_REQUEST = "Malformed JSON request";
    public static final String REQUIRED_PARAMETER_MISSING = "Required parameter '%s' is missing";
    public static final String INVALID_PARAMETER_VALUE = "Invalid value '%s' for parameter '%s'. Expected type: %s";
    public static final String NO_AVAILABLE_TRAVEL_SERVICES = "'%s' service is no longer available";

    public static final String RESOURCE_NOT_FOUND = "Requested resource not found";
    public static final String RESOURCE_NOT_FOUND_ARG = "Requested resource not found %s";
    public static final String ENDPOINT_NOT_FOUND = "Endpoint not found: %s %s";
    public static final String SERVICE_NOT_FOUND = "Travel service not found with ID: %s";
    public static final String SLOT_DETAIL_NOT_FOUND = "No '%s' slot found for travel service '%s'";
    public static final String BOOKING_NOT_FOUND = "Booking not found with ID: %s";

    public static final String INVALID_TRAVEL_SERVICE_TYPE = "Invalid travel service type";
    public static final String INVALID_BOOKING_STATUS = "Invalid booking status";

    public static final String METHOD_NOT_SUPPORTED = "HTTP method '%s' is not supported for this endpoint";
    public static final String UNSUPPORTED_MEDIA_TYPE = "Unsupported media type";
    public static final String DATA_INTEGRITY_VIOLATION = "Operation conflicts with existing data";

    public static final String REQUEST_TIMEOUT = "Request timeout. Please try again later.";
    public static final String SERVICE_UNAVAILABLE = "Service temporarily unavailable. Please try again later.";
    public static final String CONNECTION_TIMEOUT = "Connection timeout. Please try again later.";

    public static final String DATABASE_OPERATION_FAILED = "Database operation failed. Please try again later.";
    public static final String INTERNAL_ERROR = "An internal error occurred. Please try again later.";
    public static final String UNEXPECTED_ERROR = "An unexpected error occurred. Please try again later.";

    public static final String MISSING_UID_PARAMETER = "Method annotated with @%s must have a parameter annotated with @%s";
}