package com.finalproject.travelbooking.user.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRegistrationRequestDto(
        @NotBlank(message = "UID is required")
        @Pattern(regexp = "^\\d{5,15}$", message = "UID must be a numeric string between 5 and 15 digits")
        String uid,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @NotBlank(message = "Username is required")
        @Size(min = 4, max = 20, message = "Username must be between 4 and 20 characters")
        String username,

        @NotBlank(message = "Mobile number is required")
        @Pattern(regexp = "^\\+?[\\d\\s-]{10,20}$", message = "Invalid mobile number format. Can include +, digits, spaces, and dashes")
        String mobileNumber
) {
}