package com.finalproject.travelbooking.booking.data.repository;

import com.finalproject.travelbooking.booking.data.entity.BookingEntity;
import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import com.finalproject.travelbooking.user.data.entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

    @EntityGraph(attributePaths = {"travelService"})
    List<BookingEntity> findByUserAndStatus(UserEntity user, BookingEntity.Status status);

    @EntityGraph(attributePaths = {"travelService"})
    List<BookingEntity> findAllByUser(UserEntity user);

    @EntityGraph(attributePaths = {"travelService"})
    Optional<BookingEntity> findByUserAndId(UserEntity user, Long id);

    @Modifying
    @Query("UPDATE BookingEntity b SET b.status = :completedStatus WHERE b.status = :pendingStatus AND b.travelService.status = :expiredStatus")
    void completeBookingsForExpiredServices(BookingEntity.Status completedStatus, BookingEntity.Status pendingStatus, TravelServiceEntity.Status expiredStatus);
}