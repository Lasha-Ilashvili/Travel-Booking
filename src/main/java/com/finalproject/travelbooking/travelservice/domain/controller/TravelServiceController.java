package com.finalproject.travelbooking.travelservice.domain.controller;

import com.finalproject.travelbooking.travelservice.data.service.TravelService;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.FlightDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.HotelDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.TourDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.FlightDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.HotelDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.TourDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/service")
@RequiredArgsConstructor
@Tag(name = "Travel Services")
public class TravelServiceController {

    private final TravelService travelService;

    @Operation(
            summary = "Get list of travel services",
            description = "Returns a list of services that can be of type Flight, Hotel, or Tour"
    )
    @ApiResponse(
            responseCode = "200",
            content = @Content(array = @ArraySchema(
                    schema = @Schema(oneOf = {FlightDto.class, HotelDto.class, TourDto.class},
                            discriminatorProperty = "type"
                    )
            ))
    )

    @GetMapping("list")
    @ResponseStatus(HttpStatus.OK)
    public List<TravelServiceDto> getServices(
            @Parameter(schema = @Schema(allowableValues = {"flight", "hotel", "tour"}))
            @RequestParam(required = false) String type
    ) {
        return travelService.getServices(type);
    }

    @Operation(
            summary = "Get travel service details",
            description = "Returns detailed information about a specific service (Flight, Hotel, or Tour)"
    )
    @ApiResponse(
            responseCode = "200",
            content = @Content(
                    schema = @Schema(oneOf = {FlightDetailsDto.class, HotelDetailsDto.class, TourDetailsDto.class},
                            discriminatorProperty = "type"
                    )
            )
    )

    @GetMapping("details/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TravelServiceDetailsDto getServiceDetails(
            @Parameter(example = "1")
            @PathVariable @Valid @NotNull @Positive Long id
    ) {
        return travelService.getServiceDetails(id);
    }
}