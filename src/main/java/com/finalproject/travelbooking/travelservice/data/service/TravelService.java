package com.finalproject.travelbooking.travelservice.data.service;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.data.mapper.response.details.TravelServiceDetailsMapper;
import com.finalproject.travelbooking.travelservice.data.mapper.response.list.TravelServiceMapper;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceDto;
import jakarta.validation.constraints.NotNull;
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
    private final TravelServiceDetailsMapper travelServiceDetailsMapper;

    public List<TravelServiceDto> getServices(@Nullable final String type) {
        List<TravelServiceEntity> response = (type == null || type.isBlank())
                ? travelServiceRepository.findAll()
                : travelServiceRepository.findByType(valueOf(TravelServiceEntity.Type.class, type.toUpperCase()));

        return response.stream()
                .filter(TravelService::isServiceActiveAndAvailable)
                .map(travelServiceMapper::toDto)
                .toList();
    }

    public TravelServiceDetailsDto getServiceDetails(@NotNull Long id) {
        return travelServiceRepository.findById(id)
                .filter(TravelService::isServiceActiveAndAvailable)
                .map(travelServiceDetailsMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Travel service with ID " + id + " not found"));
    }

    private static boolean isServiceActiveAndAvailable(TravelServiceEntity entity) {
        return entity.getStatus() == TravelServiceEntity.Status.ACTIVE && entity.getRemainingSlots() > 0;
    }
}