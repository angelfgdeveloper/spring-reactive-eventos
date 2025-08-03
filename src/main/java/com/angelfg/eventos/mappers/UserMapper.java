package com.angelfg.eventos.mappers;

import com.angelfg.eventos.models.dtos.UserDto;
import com.angelfg.eventos.models.dtos.UserRequestDto;
import com.angelfg.eventos.models.dtos.UserResponseDto;
import com.angelfg.eventos.models.entities.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDto toUserResponseDto(UserEntity entity);

    UserEntity toEntity(UserRequestDto dto);

    UserDto toDto(UserEntity entity);
}
