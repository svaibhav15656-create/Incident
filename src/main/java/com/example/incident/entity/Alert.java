package com.example.incident.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity

@Table(name = "alerts")
public class Alert {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String eventId;

    @Column(nullable = false)
    private String errorType;

    @Column(columnDefinition = "text")
    private String message;

    @Column(nullable = false)
    private Instant receivedAt;

    protected Alert() {} // required by JPA

    public Alert(String eventId, String errorType, String message) {
        this.eventId = eventId;
        this.errorType = errorType;
        this.message = message;
        this.receivedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }
}