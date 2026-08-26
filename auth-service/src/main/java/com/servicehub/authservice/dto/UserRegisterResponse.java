package com.servicehub.authservice.dto;

import java.util.Set;

public record UserRegisterResponse(Long id,
                                   String auth0Id,
                                   String email,
                                   String firstName,
                                   String lastName,
                                   Boolean active,
                                   Boolean emailVerified) {
}
