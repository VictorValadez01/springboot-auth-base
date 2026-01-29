package com.escrow.backend.module.system.service;

import com.escrow.backend.common.exception.ResourceNotFoundException;
import com.escrow.backend.module.system.dto.HealthResponseDto;
import org.springframework.stereotype.Service;

@Service
public class SystemService {

    public HealthResponseDto getHealth() {

        return new HealthResponseDto(
                "UP",
                "escrow-backend"
        );
    }
}
