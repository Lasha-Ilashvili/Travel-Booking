package com.finalproject.travelbooking.travelservice.data.service;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.data.mapper.TravelServiceDetailsMapper;
import com.finalproject.travelbooking.travelservice.data.mapper.TravelServiceMapper;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import com.finalproject.travelbooking.travelservice.domain.dto.response.details.base.TravelServiceDetailsResponseDto;
import com.finalproject.travelbooking.travelservice.domain.dto.response.list.base.TravelServiceResponseDto;
import com.finalproject.travelbooking.util.exception.TravelBookingException;
import com.finalproject.travelbooking.util.validation.constants.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity.Status.AVAILABLE;
import static java.lang.Enum.valueOf;
import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class TravelService {

    private final TravelServiceRepository travelServiceRepository;

    private final TravelServiceMapper travelServiceMapper;
    private final TravelServiceDetailsMapper travelServiceDetailsMapper;

    public List<TravelServiceResponseDto> getServices(@Nullable final String type) {
        List<TravelServiceEntity> services;

        services = (type == null || type.isBlank()) ?
                travelServiceRepository.findByStatus(AVAILABLE) :
                travelServiceRepository.findByTypeAndStatus(
                        valueOf(TravelServiceEntity.Type.class, type.toUpperCase()),
                        AVAILABLE
                );

        return services.stream().map(travelServiceMapper::toDto).toList();
    }

    public TravelServiceDetailsResponseDto getServiceDetails(final Long id) {
        return travelServiceRepository.findByIdAndStatus(id, AVAILABLE)
                .map(travelServiceDetailsMapper::toDto)
                .orElseThrow(() -> TravelBookingException.notFound(format(ErrorMessages.SERVICE_NOT_FOUND, id)));
    }
}