package com.example.incident.service;

import org.springframework.stereotype.Service;

import com.example.incident.dto.AlertRequest;
import com.example.incident.entity.Alert;
import com.example.incident.repository.AlertRepository;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public void save(AlertRequest request) {
        Alert alert = new Alert(
                request.eventId(),
                request.errorType(),
                request.message());
        alertRepository.save(alert);
    }
}