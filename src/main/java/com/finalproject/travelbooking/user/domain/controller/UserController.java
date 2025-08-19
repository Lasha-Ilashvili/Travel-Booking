package com.finalproject.travelbooking.user.domain.controller;

import com.finalproject.travelbooking.user.data.service.UserService;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserProfileResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.UID_PATTERN;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "User Management")
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account and returns basic user information"
    )
    @ApiResponse(responseCode = "201", description = "User successfully registered", content = @Content(
            schema = @Schema(implementation = UserRegistrationResponseDto.class)
    ))
    @ApiResponse(responseCode = "400", description = INVALID_REQUEST, content = @Content)
    @ApiResponse(responseCode = "409", description = "Duplicate user data detected: UID, email, username, or mobile number already exists", content = @Content)

    @PostMapping("register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserRegistrationResponseDto register(
            @Parameter(description = "User registration details", required = true)
            @RequestBody @Valid UserRegistrationRequestDto requestDto
    ) {
        return userService.register(requestDto);
    }

    @Operation(
            summary = "Get user profile",
            description = "Retrieves a user's profile information by their unique identifier"
    )
    @ApiResponse(responseCode = "200", description = "User profile successfully retrieved", content = @Content(
            schema = @Schema(implementation = UserProfileResponseDto.class)
    ))
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)

    @GetMapping("{uid}")
    @ResponseStatus(HttpStatus.OK)
    public UserProfileResponseDto getUserProfile(
            @Parameter(description = "User unique identifier", required = true)
            @PathVariable @Pattern(regexp = UID_PATTERN, message = UID_INVALID) String uid
    ) {
        return userService.getUserProfile(uid);
    }

    @Operation(
            summary = "Update user profile",
            description = "Updates an existing user's profile information"
    )
    @ApiResponse(responseCode = "200", description = "User successfully updated", content = @Content(
            schema = @Schema(implementation = UserUpdateResponseDto.class)
    ))
    @ApiResponse(responseCode = "400", description = INVALID_REQUEST, content = @Content)
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)
    @ApiResponse(responseCode = "409", description = "Duplicate data detected: email, username, or mobile number already exists", content = @Content)
    @ApiResponse(responseCode = "422", description = NO_UPDATE_DATA, content = @Content)

    @PatchMapping("{uid}")
    @ResponseStatus(HttpStatus.OK)
    public UserUpdateResponseDto updateUser(
            @Parameter(description = "User unique identifier", required = true)
            @PathVariable @Pattern(regexp = UID_PATTERN, message = UID_INVALID) String uid,

            @Parameter(description = "User update details", required = true)
            @RequestBody @Valid UserUpdateRequestDto updateDto
    ) {
        return userService.updateUser(uid, updateDto);
    }

    @Operation(
            summary = "Delete user account",
            description = "Permanently deletes a user account by their unique identifier"
    )
    @ApiResponse(responseCode = "204", description = "User successfully deleted", content = @Content)
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)

    @DeleteMapping("{uid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(
            @Parameter(description = "User unique identifier", required = true)
            @PathVariable @Pattern(regexp = UID_PATTERN, message = UID_INVALID) String uid
    ) {
        userService.deleteUser(uid);
    }
}