package com.finalproject.travelbooking.user.domain.controller;

import com.finalproject.travelbooking.user.data.service.UserService;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "User Management")
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account and returns authentication token"
    )
    @ApiResponse(responseCode = "201", description = "User successfully registered", content = @Content(
            schema = @Schema(implementation = UserRegistrationResponseDto.class)
    ))
    @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content)
    @ApiResponse(responseCode = "409", description = "Username or mobile number already exists", content = @Content)

    @PostMapping("register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserRegistrationResponseDto register(
            @Parameter(description = "User registration details", required = true)
            @RequestBody @Valid UserRegistrationRequestDto requestDto
    ) {
        return userService.register(requestDto);
    }

    @Operation(
            summary = "Update user profile",
            description = "Updates an existing user's profile information"
    )
    @ApiResponse(responseCode = "200", description = "User successfully updated", content = @Content(
            schema = @Schema(implementation = UserUpdateResponseDto.class)
    ))
    @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content)
    @ApiResponse(responseCode = "401", description = "Unauthorized access or invalid user ID", content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicting data like duplicate email or username", content = @Content)
    @ApiResponse(responseCode = "422", description = "No update data provided", content = @Content)

    @PatchMapping("{uid}")
    public UserUpdateResponseDto updateUser(
            @Parameter(description = "User unique identifier", required = true)
            @PathVariable String uid,

            @Parameter(description = "User update details", required = true)
            @RequestBody @Valid UserUpdateRequestDto updateDto
    ) {
        return userService.updateUser(uid, updateDto);
    }
}