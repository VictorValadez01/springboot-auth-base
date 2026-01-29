package com.escrow.backend.module.user.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequestDto(
        @NotBlank(message = "Full name is required")
        String fullName
) {}
