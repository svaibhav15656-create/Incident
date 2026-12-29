package com.example.incident.controller;

import com.example.incident.dto.AlertRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/alerts")
public class AlertController {
    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String receive(@Valid @RequestBody AlertRequest alert){
        return "Received " + alert.eventId();
    }
}
