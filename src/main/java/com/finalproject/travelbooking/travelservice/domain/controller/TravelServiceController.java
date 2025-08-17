package com.finalproject.travelbooking.travelservice.domain.controller;

import com.finalproject.travelbooking.travelservice.data.service.TravelService;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/service")
@RequiredArgsConstructor
public class TravelServiceController {

    private final TravelService travelService;

    @GetMapping("list")
    public List<TravelServiceDto> getServices(
            @Parameter(
                    description = "Type of travel service",
                    schema = @Schema(allowableValues = {"flight", "hotel", "tour"})
            )
            @RequestParam(name = "type", required = false) String type
    ) {
        return travelService.getServices(type);
    }
}