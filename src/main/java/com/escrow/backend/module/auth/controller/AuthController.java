package com.escrow.backend.module.auth.controller;

import com.escrow.backend.common.response.ApiResponse;
import com.escrow.backend.module.auth.dto.LoginRequestDto;
import com.escrow.backend.module.auth.dto.LoginResponseDto;
import com.escrow.backend.module.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto dto
    ) {
        return ApiResponse.success(authService.login(dto));
    }
}
