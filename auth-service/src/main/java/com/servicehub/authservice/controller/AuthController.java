package com.servicehub.authservice.controller;

import com.servicehub.authservice.dto.LoginRequest;
import com.servicehub.authservice.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.servicehub.authservice.service.Auth0UserService;
import com.servicehub.authservice.dto.UserRegisterRequest;
import com.servicehub.authservice.dto.UserRegisterResponse;


import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final Auth0UserService auth0UserService;

//    @Autowired
//    private UserService userService;

    @GetMapping("/health")
    public String health() {

        return "AUTH SERVICE UP";
    }

    @PostMapping("/register/{roleName}")
    public ResponseEntity<UserRegisterResponse> createUser(
            @Valid @RequestBody UserRegisterRequest request, @PathVariable String roleName)
    {
        UserRegisterResponse response = auth0UserService.registerUser(request, roleName);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request)
    {
        LoginResponse response = auth0UserService.login(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/me")
    public Map<String, Object> me(JwtAuthenticationToken token) {
        return token.getTokenAttributes();
    }
}
