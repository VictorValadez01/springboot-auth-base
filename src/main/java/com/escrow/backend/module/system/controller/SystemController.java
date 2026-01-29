package com.escrow.backend.module.system.controller;

import com.escrow.backend.common.response.ApiResponse;
import com.escrow.backend.module.system.dto.HealthResponseDto;
import com.escrow.backend.module.system.service.SystemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    private final SystemService systemService;

    public SystemController(SystemService systemService) {
        this.systemService = systemService;
    }

    @GetMapping("/health")
    public ApiResponse<HealthResponseDto> health() {
        return ApiResponse.success(systemService.getHealth());
    }
}
