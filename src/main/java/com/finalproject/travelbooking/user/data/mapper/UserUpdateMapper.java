package com.finalproject.travelbooking.user.data.mapper;

import com.finalproject.travelbooking.user.data.entity.UserEntity;
import com.finalproject.travelbooking.user.domain.dto.request.UserUpdateRequestDto;
import com.finalproject.travelbooking.user.domain.dto.response.UserUpdateResponseDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserUpdateMapper {
    void updateUserFromDto(@MappingTarget UserEntity userEntity, UserUpdateRequestDto updateDto);

    UserUpdateResponseDto toUserUpdateResponseDto(UserEntity userEntity);
}