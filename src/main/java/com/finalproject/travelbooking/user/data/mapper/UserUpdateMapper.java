package com.finalproject.travelbooking.user.data.mapper;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserUpdateMapper {
    void updateUserFromDto(@MappingTarget UserEntity userEntity, UserUpdateRequestDto updateDto);

    @Mapping(target = "active", constant = "true")
    void updateUserFromDto(@MappingTarget UserEntity userEntity, UserRegistrationRequestDto registerDto);

    UserUpdateResponseDto toUserUpdateResponseDto(UserEntity userEntity);
}