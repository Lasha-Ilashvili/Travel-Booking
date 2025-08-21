package com.finalproject.travelbooking.user.data.service;

import com.finalproject.travelbooking.util.component.CurrentUserContext;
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
import com.finalproject.travelbooking.util.validation.annotation.user.RequiresAuth;
import com.finalproject.travelbooking.util.validation.annotation.user.Uid;
import com.finalproject.travelbooking.util.validation.constants.ErrorMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Supplier;

import static com.finalproject.travelbooking.util.exception.TravelBookingException.*;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final CurrentUserContext currentUserContext;

    private final UserRegistrationMapper userRegistrationMapper;
    private final UserUpdateMapper userUpdateMapper;
    private final UserProfileMapper userProfileMapper;

    @Transactional
    public UserRegistrationResponseDto register(final UserRegistrationRequestDto requestDto) {
        final UserEntity userEntity;

        final Optional<UserEntity> previousUser = userRepository.findByUid(requestDto.uid());
        if (previousUser.isPresent() && !previousUser.get().isActive()) {
            userUpdateMapper.updateUserFromDto(previousUser.get(), requestDto);
            userEntity = previousUser.get();
        } else {
            checkDuplicateUser(requestDto.uid(), requestDto.email(), requestDto.username(), requestDto.mobileNumber());
            userEntity = userRegistrationMapper.toUserEntity(requestDto);
        }

        final UserEntity savedUser = userRepository.save(userEntity);

        return userRegistrationMapper.toUserResponseDto(savedUser);
    }

    @RequiresAuth
    public UserProfileResponseDto getUserProfile(@Uid final String ignoredUid) {
        return userProfileMapper.toUserProfileDto(currentUserContext.getUser());
    }

    @RequiresAuth
    @Transactional
    public UserUpdateResponseDto updateUser(@Uid final String ignoredUid, final UserUpdateRequestDto updateDto) {
        final UserEntity userEntity = currentUserContext.getUser();

        final UserUpdateRequestDto normalizedDto = updateDto.normalizedWith(userEntity);

        if (!UserUpdateRequestDto.hasUpdates(normalizedDto))
            throw businessError(ErrorMessages.NO_UPDATE_DATA);

        checkDuplicateUser(null, normalizedDto.email(), normalizedDto.username(), normalizedDto.mobileNumber());

        userUpdateMapper.updateUserFromDto(userEntity, normalizedDto);
        final UserEntity updatedUser = userRepository.save(userEntity);

        return userUpdateMapper.toUserUpdateResponseDto(updatedUser);
    }

    @RequiresAuth
    @Transactional
    public void deactivateUser(@Uid final String ignoredUid) {
        final UserEntity user = currentUserContext.getUser();
        user.setActive(false);
        userRepository.save(user);
    }

    private void checkDuplicateUser(final String uid, final String email, final String username, final String mobileNumber) {
        final Map<String, Supplier<Optional<UserEntity>>> map = new LinkedHashMap<>();

        map.put(ErrorMessages.UID_EXISTS, () -> userRepository.findByUidAndActiveTrue(uid));
        map.put(ErrorMessages.EMAIL_EXISTS, () -> userRepository.findByEmail(email));
        map.put(ErrorMessages.USERNAME_EXISTS, () -> userRepository.findByUsername(username));
        map.put(ErrorMessages.MOBILE_EXISTS, () -> userRepository.findByMobileNumber(mobileNumber));

        map.forEach((message, user) -> {
            if (user.get().isPresent()) throw conflict(message);
        });
    }
}