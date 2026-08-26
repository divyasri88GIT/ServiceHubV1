package com.servicehub.authservice.dto;

public record UserRegisterRequest(
                                  String email,
                                  String password,
                                  String firstName,
                                  String lastName,
                                  String phone
                                  ) {
}
