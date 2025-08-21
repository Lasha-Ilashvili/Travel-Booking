package com.finalproject.travelbooking.booking.data.service;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import com.finalproject.travelbooking.booking.data.entity.BookingEntity.BookingEntityBuilder;
import com.finalproject.travelbooking.booking.data.mapper.BookingCreationMapper;
import com.finalproject.travelbooking.booking.data.mapper.BookingsMapper;
import com.finalproject.travelbooking.booking.data.repository.BookingRepository;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingCreationResponseDto;
import com.finalproject.travelbooking.booking.domain.dto.response.BookingResponseDto;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.util.component.CurrentUserContext;
import com.finalproject.travelbooking.util.validation.annotation.user.RequiresAuth;
import com.finalproject.travelbooking.util.validation.annotation.user.Uid;
import com.finalproject.travelbooking.util.validation.constants.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static com.finalproject.travelbooking.booking.data.entity.BookingEntity.Status.*;
import static com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity.Status.*;
import static com.finalproject.travelbooking.util.exception.TravelBookingException.*;
import static com.finalproject.travelbooking.util.validation.constants.ErrorMessages.*;
import static com.finalproject.travelbooking.util.validation.constants.ValidationPatterns.CANCELLATION_DATE;
import static java.lang.String.format;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TravelServiceRepository travelServiceRepository;

    private final CurrentUserContext currentUserContext;

    private final BookingCreationMapper bookingCreationMapper;
    private final BookingsMapper bookingsMapper;

    @RequiresAuth
    @Transactional
    public BookingCreationResponseDto createBooking(@Uid final String ignoredUserId, final Long serviceId, final String slotDetail) {
        final TravelServiceEntity travelService = validateAndGetTravelService(serviceId);

        final BookingEntityBuilder bookingBuilder = BookingEntity.builder();

        setSlotDetail(slotDetail, bookingBuilder, travelService);

        updateBookedTravelService(travelService, slotDetail);

        final BookingEntity savedBooking = bookingRepository.save(bookingBuilder
                .user(currentUserContext.getUser())
                .travelService(travelService)
                .bookingTime(LocalDateTime.now())
                .build()
        );

        return bookingCreationMapper.toBookingCreationDto(savedBooking);
    }

    @RequiresAuth
    public List<BookingResponseDto> getUserBookings(@Uid final String ignoredUserId, final String status) {
        final UserEntity user = currentUserContext.getUser();

        final List<BookingEntity> bookings = (status == null || status.isBlank()) ?
                bookingRepository.findAllByUser(user) :
                bookingRepository.findByUserAndStatus(user, BookingEntity.Status.valueOf(status.toUpperCase()));

        return bookings.stream().map(bookingsMapper::toBookingResponseDto).toList();
    }

    @RequiresAuth
    @Transactional
    public void cancelBooking(@Uid final String ignoredUid, final Long bookingId) {
        final BookingEntity booking = bookingRepository.findByUserAndId(currentUserContext.getUser(), bookingId)
                .orElseThrow(() -> notFound(format(BOOKING_NOT_FOUND, bookingId)));

        if (booking.getStatus() != PENDING)
            throw conflict(format(BOOKING_NOT_PENDING_ARG, booking.getStatus().name().toLowerCase()));

        final TravelServiceEntity travelService = booking.getTravelService();

        if (isAfterCancellationDate(travelService))
            throw businessError(format(ErrorMessages.AFTER_CANCELLATION_DATE_ARG, travelService.getTitle()));

        updateCancelledTravelService(travelService, booking.getSlotDetail());
        booking.setStatus(CANCELLED);

        bookingRepository.save(booking);
    }

    private TravelServiceEntity validateAndGetTravelService(final Long serviceId) {
        final TravelServiceEntity travelService = travelServiceRepository.findById(serviceId)
                .orElseThrow(() -> notFound(format(SERVICE_NOT_FOUND, serviceId)));

        if (travelService.getStatus() != AVAILABLE)
            throw notFound(format(ErrorMessages.NO_AVAILABLE_TRAVEL_SERVICES, travelService.getTitle()));

        return travelService;
    }

    private void setSlotDetail(final String slotDetail, final BookingEntityBuilder bookingBuilder, final TravelServiceEntity travelService) {
        if (travelService.getType() == TravelServiceEntity.Type.TOUR) {
            bookingBuilder.slotDetail(null);
            return;
        }

        if (slotDetail == null || slotDetail.isBlank())
            throw validationError(SLOT_DETAIL_REQUIRED);

        if (!travelService.getSlotDetails().contains(slotDetail))
            throw notFound(format(SLOT_DETAIL_NOT_FOUND, slotDetail, travelService.getTitle()));

        bookingBuilder.slotDetail(slotDetail);
    }

    private void updateBookedTravelService(final TravelServiceEntity travelService, final String slotDetail) {
        travelService.getSlotDetails().remove(slotDetail);
        travelService.setRemainingSlots(travelService.getRemainingSlots() - 1);

        if (travelService.getRemainingSlots() == 0) travelService.setStatus(SOLD_OUT);
    }

    private boolean isAfterCancellationDate(final TravelServiceEntity travelService) {
        return LocalDateTime.now().plusDays(CANCELLATION_DATE).isAfter(travelService.getStartTime());
    }

    private void updateCancelledTravelService(final TravelServiceEntity travelService, final String slotDetail) {
        if (slotDetail != null) {
            travelService.getSlotDetails().add(slotDetail);
        }

        travelService.setRemainingSlots(travelService.getRemainingSlots() + 1);
        travelService.setStatus(AVAILABLE);
    }
}