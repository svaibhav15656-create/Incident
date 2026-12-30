package com.example.incident.controller;

import com.example.incident.dto.AlertRequest;
import com.example.incident.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String receive(@Valid @RequestBody AlertRequest alert) {
        alertService.save(alert);
        return "Received " + alert.eventId();
    }
}