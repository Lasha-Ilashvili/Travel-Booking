package com.finalproject.travelbooking.travelservice.domain.controller;

import com.finalproject.travelbooking.travelservice.data.service.TravelService;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.FlightDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.HotelDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.TourDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.FlightResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.HotelResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.TourResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceResponseDto;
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

import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.INVALID_TRAVEL_SERVICE_TYPE;
import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.RESOURCE_NOT_FOUND;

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
    @ApiResponse(responseCode = "200", content = @Content(array = @ArraySchema(
            schema = @Schema(oneOf = {FlightResponseDto.class, HotelResponseDto.class, TourResponseDto.class}, discriminatorProperty = "type")
    )))
    @ApiResponse(responseCode = "400", description = INVALID_TRAVEL_SERVICE_TYPE, content = @Content)

    @GetMapping("list")
    @ResponseStatus(HttpStatus.OK)
    public List<TravelServiceResponseDto> getServices(
            @Parameter(schema = @Schema(allowableValues = {"flight", "hotel", "tour"}))
            @RequestParam(required = false) String type
    ) {
        return travelService.getServices(type);
    }

    @Operation(
            summary = "Get travel service details",
            description = "Returns detailed information about a specific service (Flight, Hotel, or Tour)"
    )
    @ApiResponse(responseCode = "200", content = @Content(
            schema = @Schema(oneOf = {FlightDetailsResponseDto.class, HotelDetailsResponseDto.class, TourDetailsResponseDto.class}, discriminatorProperty = "type")
    ))
    @ApiResponse(responseCode = "404", description = RESOURCE_NOT_FOUND, content = @Content)

    @GetMapping("details/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TravelServiceDetailsResponseDto getServiceDetails(
            @Parameter(example = "1")
            @PathVariable @Valid @NotNull @Positive Long id
    ) {
        return travelService.getServiceDetails(id);
    }
}