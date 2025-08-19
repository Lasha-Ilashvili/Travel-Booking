package com.finalproject.travelbooking.user.data.mapper;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.domain.dto.request.UserRegistrationRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserRegistrationResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserRegistrationMapper {
    UserEntity toUserEntity(UserRegistrationRequestDto userRegistrationRequestDto);

    UserRegistrationResponseDto toUserResponseDto(UserEntity userEntity);
}