package com.finalproject.travelbooking.booking.data.repository;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import com.finalproject.travelbooking.user.data.entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

    @EntityGraph(attributePaths = {"travelService"})
    List<BookingEntity> findByUserAndStatus(UserEntity user, BookingEntity.Status status);

    @EntityGraph(attributePaths = {"travelService"})
    List<BookingEntity> findAllByUser(UserEntity user);
}