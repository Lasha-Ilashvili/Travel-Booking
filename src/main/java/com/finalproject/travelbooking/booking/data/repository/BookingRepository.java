package com.finalproject.travelbooking.booking.data.repository;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
}