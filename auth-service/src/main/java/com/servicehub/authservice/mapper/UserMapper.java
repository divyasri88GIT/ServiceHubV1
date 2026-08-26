package com.servicehub.authservice.mapper;

import com.servicehub.authservice.entity.User;
import com.servicehub.authservice.dto.UserRegisterResponse;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserRegisterResponse toResponse(User user);
}
