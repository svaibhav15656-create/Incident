package com.example.incident;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/alerts")
public class AlertController {
    @PostMapping
    @ResponseStatus(HttpStatus.Accepted)
    public String receive(@Valid @RequestBody AlertRequest alert){
        return "Received " + alert.eventId();
    }
}
