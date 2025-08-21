package com.finalproject.travelbooking.user.data.repository;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUid(String uid);

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByUidAndActiveTrue(String uid);

    Optional<UserEntity> findByMobileNumber(String mobileNumber);
}