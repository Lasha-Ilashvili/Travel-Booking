package com.finalproject.travelbooking.travelservice.data.service;

import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TravelService {

    private final TravelServiceRepository travelServiceRepository;


}