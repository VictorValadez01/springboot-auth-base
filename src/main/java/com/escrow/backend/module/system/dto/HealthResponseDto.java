package com.escrow.backend.module.system.dto;

import java.time.OffsetDateTime;

public class HealthResponseDto {

    private String status;
    private String service;
    private OffsetDateTime timestamp;

    public HealthResponseDto(String status, String service) {
        this.status = status;
        this.service = service;
        this.timestamp = OffsetDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public String getService() {
        return service;
    }

    public OffsetDateTime getTimestamp() {
        return timestamp;
    }
}
