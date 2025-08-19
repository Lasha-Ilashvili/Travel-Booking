package com.finalproject.travelbooking.user.data.service;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.data.mapper.UserProfileMapper;
import com.finalproject.travelbooking.user.data.mapper.UserRegistrationMapper;
import com.finalproject.travelbooking.user.data.mapper.UserUpdateMapper;
import com.finalproject.travelbooking.user.data.repository.UserRepository;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserProfileResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import com.finalproject.travelbooking.util.validation.annotation.RequiresAuth;
import com.finalproject.travelbooking.util.validation.annotation.Uid;
import com.finalproject.travelbooking.util.validation.aspect.AuthValidationAspect;
import com.finalproject.travelbooking.util.exception.TravelBookingException;
import com.finalproject.travelbooking.util.validation.constants.ErrorMessages;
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
    private final UserProfileMapper userProfileMapper;

    @Transactional
    public UserRegistrationResponseDto register(final UserRegistrationRequestDto requestDto) {
        checkDuplicateUser(requestDto.uid(), requestDto.email(), requestDto.username(), requestDto.mobileNumber());

        UserEntity userEntity = userRegistrationMapper.toUserEntity(requestDto);
        UserEntity savedUser = userRepository.save(userEntity);

        return userRegistrationMapper.toUserResponseDto(savedUser);
    }

    @RequiresAuth
    public UserProfileResponseDto getUserProfile(@Uid String ignoredUid) {
        UserEntity userEntity = AuthValidationAspect.currentUser.get();
        return userProfileMapper.toUserProfileDto(userEntity);
    }

    @RequiresAuth
    @Transactional
    public UserUpdateResponseDto updateUser(@Uid String ignoredUid, final UserUpdateRequestDto updateDto) {
        UserEntity userEntity = AuthValidationAspect.currentUser.get();

        UserUpdateRequestDto normalizedDto = updateDto.normalizedWith(userEntity);

        if (!UserUpdateRequestDto.hasUpdates(normalizedDto))
            throw TravelBookingException.businessError(ErrorMessages.NO_UPDATE_DATA);

        checkDuplicateUser(null, normalizedDto.email(), normalizedDto.username(), normalizedDto.mobileNumber());

        userUpdateMapper.updateUserFromDto(userEntity, normalizedDto);
        UserEntity updatedUser = userRepository.save(userEntity);

        return userUpdateMapper.toUserUpdateResponseDto(updatedUser);
    }

    @RequiresAuth
    @Transactional
    public void deleteUser(@Uid String ignoredUid) {
        UserEntity userEntity = AuthValidationAspect.currentUser.get();
        userRepository.delete(userEntity);
    }

    private void checkDuplicateUser(final String uid, final String email, final String username, final String mobileNumber) {
        Map<String, Supplier<Optional<UserEntity>>> map = new LinkedHashMap<>();

        map.put(ErrorMessages.UID_EXISTS, () -> userRepository.findByUid(uid));
        map.put(ErrorMessages.EMAIL_EXISTS, () -> userRepository.findByEmail(email));
        map.put(ErrorMessages.USERNAME_EXISTS, () -> userRepository.findByUsername(username));
        map.put(ErrorMessages.MOBILE_EXISTS, () -> userRepository.findByMobileNumber(mobileNumber));

        map.forEach((message, user) -> {
            if (user.get().isPresent()) throw TravelBookingException.conflict(message);
        });
    }
}