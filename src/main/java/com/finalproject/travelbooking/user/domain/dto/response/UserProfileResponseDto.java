package com.finalproject.travelbooking.user.domain.dto.response;

public record UserProfileResponseDto(
        String uid,
        String username,
        String firstName,
        String lastName,
        String email,
        String mobileNumber
) {
}