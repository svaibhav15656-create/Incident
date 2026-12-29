package com.example.incident.dto;

import jakarta.validation.constraints.NotBlank;

public record AlertRequest(
        @NotBlank String eventId,
        @NotBlank String errorType,
        String message) {}