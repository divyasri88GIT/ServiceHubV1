package com.servicehub.authservice.service;

import com.servicehub.authservice.dto.LoginRequest;
import com.servicehub.authservice.dto.LoginResponse;
import com.servicehub.authservice.dto.UserRegisterRequest;
import com.servicehub.authservice.dto.UserRegisterResponse;
import com.servicehub.authservice.entity.User;
import org.springframework.security.oauth2.jwt.Jwt;

public interface Auth0UserService {

//    UserRegisterResponse sync(Jwt jwt);
    UserRegisterResponse registerUser(UserRegisterRequest request, String roleName);
    LoginResponse login(LoginRequest request);
}