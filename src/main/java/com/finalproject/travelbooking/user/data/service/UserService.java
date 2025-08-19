package com.finalproject.travelbooking.user.data.service;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.data.mapper.UserRegistrationMapper;
import com.finalproject.travelbooking.user.data.mapper.UserUpdateMapper;
import com.finalproject.travelbooking.user.data.repository.UserRepository;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import com.finalproject.travelbooking.util.annotation.RequiresAuth;
import com.finalproject.travelbooking.util.annotation.Uid;
import com.finalproject.travelbooking.util.aspect.AuthValidationAspect;
import com.finalproject.travelbooking.util.exception.TravelBookingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final UserRegistrationMapper userRegistrationMapper;
    private final UserUpdateMapper userUpdateMapper;

    @Transactional
    public UserRegistrationResponseDto register(final UserRegistrationRequestDto requestDto) {
        checkDuplicateUser(requestDto.uid(), requestDto.email(), requestDto.username(), requestDto.mobileNumber());

        UserEntity userEntity = userRegistrationMapper.toUserEntity(requestDto);
        UserEntity savedUser = userRepository.save(userEntity);

        return userRegistrationMapper.toUserResponseDto(savedUser);
    }

    @RequiresAuth
    @Transactional
    public UserUpdateResponseDto updateUser(@Uid String ignoredUid, UserUpdateRequestDto updateDto) {
        if (!updateDto.hasUpdates()) throw TravelBookingException.businessError("No update data provided");

        checkDuplicateUser(null, updateDto.email(), updateDto.username(), updateDto.mobileNumber());

        UserEntity userEntity = AuthValidationAspect.currentUser.get();

        userUpdateMapper.updateUserFromDto(userEntity, updateDto);
        UserEntity updatedUser = userRepository.save(userEntity);

        return userUpdateMapper.toUserUpdateResponseDto(updatedUser);
    }

    private void checkDuplicateUser(final String uid, final String email, final String username, final String mobileNumber) {
        Map<String, Supplier<Optional<UserEntity>>> map = new LinkedHashMap<>();

        map.put("UID already registered", () -> userRepository.findByUid(uid));
        map.put("Email already registered", () -> userRepository.findByEmail(email));
        map.put("Username already exists", () -> userRepository.findByUsername(username));
        map.put("Mobile number already registered", () -> userRepository.findByMobileNumber(mobileNumber));

        map.forEach((message, user) -> {
            if (user.get().isPresent()) throw TravelBookingException.conflict(message);
        });
    }
}