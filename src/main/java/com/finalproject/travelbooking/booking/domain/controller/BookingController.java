package com.finalproject.travelbooking.booking.domain.controller;

import com.finalproject.travelbooking.booking.data.service.BookingService;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingCreationResponseDto;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingResponseDto;
import com.finalproject.travelbooking.util.validation.annotation.booking.ValidBookingStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.CANCELLATION_DATE;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.UID_PATTERN;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
@Tag(name = "Booking Management")
public class BookingController {

    private final BookingService bookingService;

    @Operation(
            summary = "Create a new booking",
            description = "Creates a booking (reservation) for a user on a specific travel service"
    )
    @ApiResponse(responseCode = "201", description = "Booking successfully created", content = @Content(
            schema = @Schema(implementation = BookingCreationResponseDto.class)
    ))
    @ApiResponse(responseCode = "400", description = INVALID_REQUEST, content = @Content)
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)
    @ApiResponse(responseCode = "404", description = RESOURCE_NOT_FOUND, content = @Content)

    @PostMapping("{user-id}/{service-id}")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingCreationResponseDto createBooking(
            @Parameter(description = "User ID", required = true)
            @PathVariable(name = "user-id") @Pattern(regexp = UID_PATTERN, message = UID_INVALID) final String userId,

            @Parameter(description = "Service ID", required = true, example = "1")
            @PathVariable(name = "service-id") @Positive final Long serviceId,

            @Parameter(description = "Slot detail (e.g., flight seat number, hotel room number). Required for flights and hotels, optional for tours.", example = "A12")
            @RequestParam(name = "slot-detail", required = false) final String slotDetail
    ) {
        return bookingService.createBooking(userId, serviceId, slotDetail);
    }

    @Operation(
            summary = "Get user bookings",
            description = "Retrieves all bookings for a user with optional status filtering"
    )
    @ApiResponse(responseCode = "200", description = "Bookings successfully retrieved", content = @Content(schema = @Schema(implementation = BookingResponseDto.class)))
    @ApiResponse(responseCode = "400", description = INVALID_BOOKING_STATUS, content = @Content)
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)

    @GetMapping("{user-id}")
    @ResponseStatus(HttpStatus.OK)
    public List<BookingResponseDto> getUserBookings(
            @Parameter(description = "User ID", required = true)
            @PathVariable(name = "user-id") @Pattern(regexp = UID_PATTERN, message = UID_INVALID) final String userId,

            @Parameter(description = "Filter bookings by status (active, cancelled, completed)", schema = @Schema(allowableValues = {"active", "cancelled", "completed"}))
            @RequestParam(required = false) @ValidBookingStatus final String status
    ) {
        return bookingService.getUserBookings(userId, status);
    }

    @Operation(
            summary = "Cancel booking",
            description = "Cancels an existing booking for a specific user and service, max " + CANCELLATION_DATE + " days before service start date"
    )
    @ApiResponse(responseCode = "204", description = "Booking successfully cancelled")
    @ApiResponse(responseCode = "400", description = INVALID_REQUEST, content = @Content)
    @ApiResponse(responseCode = "401", description = ACCESS_DENIED, content = @Content)
    @ApiResponse(responseCode = "404", description = RESOURCE_NOT_FOUND, content = @Content)
    @ApiResponse(responseCode = "409", description = BOOKING_NOT_PENDING, content = @Content)
    @ApiResponse(responseCode = "422", description = AFTER_CANCELLATION_DATE, content = @Content)

    @PatchMapping("{user-id}/cancel/{booking-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(
            @Parameter(description = "User ID", required = true)
            @PathVariable(name = "user-id") @Pattern(regexp = UID_PATTERN, message = UID_INVALID) final String userId,

            @Parameter(description = "Booking ID", example = "1", required = true)
            @PathVariable(name = "booking-id") @Positive final Long bookingId
    ) {
        bookingService.cancelBooking(userId, bookingId);
    }
}