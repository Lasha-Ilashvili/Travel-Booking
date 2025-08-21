package com.finalproject.travelbooking.util.job;

import com.finalproject.travelbooking.booking.data.repository.BookingRepository;
import com.finalproject.travelbooking.travelservice.data.repository.TravelServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static com.finalproject.travelbooking.booking.data.entity.BookingEntity.Status.*;
import static com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity.Status.*;

@Component
@RequiredArgsConstructor
public class TravelServiceExpirationCleanUpJob {

    private final TravelServiceRepository travelServiceRepository;
    private final BookingRepository bookingRepository;

    @Scheduled(cron = "${travelbooking.job.expiry-cron}")
    @Transactional
    public void expireServicesAndCompleteBookings() {
        travelServiceRepository.expirePastDueServices(EXPIRED, AVAILABLE, LocalDateTime.now());
        bookingRepository.completeBookingsForExpiredServices(COMPLETED, PENDING, EXPIRED);
    }
}