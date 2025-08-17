package com.finalproject.travelbooking.travelservice.domain.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/service")
public class TravelServiceController {


    @GetMapping("list")
    public List<String> listServices() {
        return List.of("sa");
    }
}