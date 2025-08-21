package com.finalproject.travelbooking.travelservice.data.repository;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TravelServiceRepository extends JpaRepository<TravelServiceEntity, Long> {

    List<TravelServiceEntity> findByTypeAndStatus(TravelServiceEntity.Type type, TravelServiceEntity.Status status);

    List<TravelServiceEntity> findByStatus(TravelServiceEntity.Status status);

    Optional<TravelServiceEntity> findByIdAndStatus(Long id, TravelServiceEntity.Status status);

    @Modifying
    @Query("UPDATE TravelServiceEntity t SET t.status = :expiredStatus WHERE t.status = :availableStatus AND t.endTime < :now")
    void expirePastDueServices(TravelServiceEntity.Status expiredStatus, TravelServiceEntity.Status availableStatus, LocalDateTime now);
}