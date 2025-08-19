package com.finalproject.travelbooking.user.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateRequestDto(
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @Size(min = 4, max = 20, message = "Username must be between 4 and 20 characters")
        String username,

        @Email(message = "Invalid email format")
        String email,

        @Pattern(regexp = "^\\+?[\\d\\s-]{10,20}$", message = "Invalid mobile number format. Can include +, digits, spaces, and dashes")
        String mobileNumber
) {
    public boolean hasUpdates() {
        return firstName != null || lastName != null || username != null ||
                email != null || mobileNumber != null;
    }
}