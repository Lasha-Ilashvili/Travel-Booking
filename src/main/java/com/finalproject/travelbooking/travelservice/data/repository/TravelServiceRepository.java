package com.finalproject.travelbooking.travelservice.data.repository;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TravelServiceRepository extends JpaRepository<TravelServiceEntity, Long> {

    List<TravelServiceEntity> findByTypeAndStatus(TravelServiceEntity.Type type, TravelServiceEntity.Status status);

    List<TravelServiceEntity> findByStatus(TravelServiceEntity.Status status);

    Optional<TravelServiceEntity> findByIdAndStatus(Long id, TravelServiceEntity.Status status);
}