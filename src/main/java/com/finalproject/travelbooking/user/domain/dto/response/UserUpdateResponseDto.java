package com.finalproject.travelbooking.user.domain.dto.response;

public record UserUpdateResponseDto(
        String firstName,
        String lastName,
        String username,
        String email,
        String mobileNumber
) {
}