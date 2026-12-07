package com.companny.pinponalv.shoptech.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record UserRequest(
        @NotBlank(message = "cannot be empty") String name,
        @NotBlank(message = "cannot be empty") String lastName,
        @NotBlank(message = "cannot be empty") String phoneNumber,
        @NotBlank @Email(message = "cannot be empty") String email,
        @NotBlank(message = "cannot be empy") String password,
        Set<RoleIdRequest> roles
) {}
