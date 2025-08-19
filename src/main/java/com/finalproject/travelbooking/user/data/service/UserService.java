package com.finalproject.travelbooking.user.data.service;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.data.mapper.UserRegistrationMapper;
import com.finalproject.travelbooking.user.data.repository.UserRepository;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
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

    @Transactional
    public UserRegistrationResponseDto register(final UserRegistrationRequestDto requestDto) {
        checkDuplicateUser(requestDto);

        UserEntity userEntity = userRegistrationMapper.toUserEntity(requestDto);
        UserEntity savedUser = userRepository.save(userEntity);

        return userRegistrationMapper.toUserResponseDto(savedUser);
    }

    private void checkDuplicateUser(final UserRegistrationRequestDto requestDto) {
        Map<String, Supplier<Optional<UserEntity>>> map = new LinkedHashMap<>();

        map.put("UID already registered", () -> userRepository.findByUid(requestDto.uid()));
        map.put("Email already registered", () -> userRepository.findByEmail(requestDto.email()));
        map.put("Username already exists", () -> userRepository.findByUsername(requestDto.username()));
        map.put("Mobile number already registered", () -> userRepository.findByMobileNumber(requestDto.mobileNumber()));

        map.forEach((message, user) -> {
            if (user.get().isPresent()) throw TravelBookingException.conflict(message);
        });
    }
}