package com.finalproject.travelbooking.travelservice.data.service;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.data.mapper.TravelServiceDetailsMapper;
import com.finalproject.travelbooking.travelservice.data.mapper.TravelServiceMapper;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceResponseDto;
import com.finalproject.travelbooking.util.exception.TravelBookingException;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import static com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity.Status.ACTIVE;
import static java.lang.Enum.valueOf;

@Service
@RequiredArgsConstructor
public class TravelService {

    private final TravelServiceRepository travelServiceRepository;

    private final TravelServiceMapper travelServiceMapper;
    private final TravelServiceDetailsMapper travelServiceDetailsMapper;

    public List<TravelServiceResponseDto> getServices(@Nullable final String type) {
        if (type == null || type.isBlank()) {
            return travelServiceRepository.findByStatus(ACTIVE).stream()
                    .map(travelServiceMapper::toDto)
                    .toList();
        }

        if (!TravelServiceEntity.Type.isValidType(type)) {
            throw TravelBookingException.validationError("Invalid travel service type: " + type + ". Allowed values are: " +
                    Arrays.stream(TravelServiceEntity.Type.values()).map(t -> t.name().toLowerCase()).toList());
        }

        List<TravelServiceEntity> response = travelServiceRepository.findByTypeAndStatus(valueOf(TravelServiceEntity.Type.class, type.toUpperCase()), ACTIVE);

        return response.stream().map(travelServiceMapper::toDto).toList();
    }

    public TravelServiceDetailsResponseDto getServiceDetails(Long id) {
        return travelServiceRepository.findByIdAndStatus(id, ACTIVE)
                .map(travelServiceDetailsMapper::toDto)
                .orElseThrow(() -> TravelBookingException.notFound("Travel service with ID " + id + " not found"));
    }
}