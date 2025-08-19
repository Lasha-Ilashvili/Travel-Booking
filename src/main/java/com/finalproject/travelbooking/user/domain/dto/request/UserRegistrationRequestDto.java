package com.finalproject.travelbooking.user.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.*;

public record UserRegistrationRequestDto(
        @NotBlank(message = UID_REQUIRED)
        @Pattern(regexp = UID_PATTERN, message = UID_INVALID)
        String uid,

        @NotBlank(message = EMAIL_REQUIRED)
        @Email(message = EMAIL_INVALID)
        String email,

        @NotBlank(message = FIRST_NAME_REQUIRED)
        @Pattern(regexp = NAME_PATTERN, message = NAME_SIZE_INVALID)
        String firstName,

        @NotBlank(message = LAST_NAME_REQUIRED)
        @Pattern(regexp = NAME_PATTERN, message = NAME_SIZE_INVALID)
        String lastName,

        @NotBlank(message = USERNAME_REQUIRED)
        @Pattern(regexp = USERNAME_PATTERN, message = USERNAME_INVALID)
        String username,

        @NotBlank(message = MOBILE_REQUIRED)
        @Pattern(regexp = MOBILE_PATTERN, message = MOBILE_INVALID)
        String mobileNumber
) {
}