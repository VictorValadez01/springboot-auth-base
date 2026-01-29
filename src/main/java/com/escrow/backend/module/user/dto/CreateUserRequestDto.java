package com.escrow.backend.module.user.dto;
import com.escrow.backend.module.user.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public record CreateUserRequestDto(
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email")
        String email,

        @NotBlank(message = "Full name is required")
        String fullName,

        String password,

        Role role,

        Boolean enabled
) {}
