package com.example.incident;

import jakarta.validation.constraints.NotBlank;

public record AlertRequest(
        @NotBlank String eventId,
        @NotBlank String errorType,
        String message) {}