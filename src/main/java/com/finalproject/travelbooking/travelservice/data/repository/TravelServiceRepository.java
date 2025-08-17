package com.finalproject.travelbooking.travelservice.data.repository;

import com.finalproject.travelbooking.travelservice.data.entity.base.TravelServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelServiceRepository extends JpaRepository<TravelServiceEntity, Long> {
}