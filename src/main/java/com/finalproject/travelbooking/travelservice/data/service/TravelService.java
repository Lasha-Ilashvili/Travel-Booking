package com.finalproject.travelbooking.travelservice.data.service;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.data.mapper.response.list.TravelServiceMapper;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.lang.Enum.valueOf;

@Service
@RequiredArgsConstructor
public class TravelService {

    private final TravelServiceRepository travelServiceRepository;
    private final TravelServiceMapper travelServiceMapper;

    public List<TravelServiceDto> getServices(@Nullable final String type) {
        List<TravelServiceEntity> response = (type == null || type.isBlank()) ?
                travelServiceRepository.findAll() :
                travelServiceRepository.findByType(valueOf(TravelServiceEntity.Type.class, type.toUpperCase()));

        return response.stream()
                .filter(entity ->
                        entity.getStatus() == TravelServiceEntity.Status.ACTIVE && entity.getRemainingSlots() > 0
                )
                .map(travelServiceMapper::toDto)
                .toList();
    }
}