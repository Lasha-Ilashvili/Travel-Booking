package com.finalproject.travelbooking.user.domain.dto.request;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

import java.util.Objects;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.*;

public record UserUpdateRequestDto(
        @Pattern(regexp = NAME_PATTERN, message = NAME_SIZE_INVALID)
        String firstName,

        @Pattern(regexp = NAME_PATTERN, message = NAME_SIZE_INVALID)
        String lastName,

        @Pattern(regexp = USERNAME_PATTERN, message = USERNAME_INVALID)
        String username,

        @Email(message = EMAIL_INVALID)
        String email,

        @Pattern(regexp = MOBILE_PATTERN, message = MOBILE_INVALID)
        String mobileNumber
) {
    public UserUpdateRequestDto normalizedWith(UserEntity user) {
        return new UserUpdateRequestDto(
                Objects.equals(firstName, user.getFirstName()) ? null : firstName,
                Objects.equals(lastName, user.getLastName()) ? null : lastName,
                Objects.equals(username, user.getUsername()) ? null : username,
                Objects.equals(email, user.getEmail()) ? null : email,
                Objects.equals(mobileNumber, user.getMobileNumber()) ? null : mobileNumber
        );
    }

    public static boolean hasUpdates(UserUpdateRequestDto dto) {
        return dto.firstName != null || dto.lastName != null || dto.username != null ||
                dto.email != null || dto.mobileNumber != null;
    }
}