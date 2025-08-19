package com.finalproject.travelbooking.user.data.mapper;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.domain.dto.response.UserProfileResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserProfileMapper {
    UserProfileResponseDto toUserProfileDto(UserEntity userEntity);
}