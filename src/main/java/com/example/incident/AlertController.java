package com.example.incident;


@RestController
@RequestMapping("/api/webhooks/alerts")
public class AlertController {
    @PostMapping
    @ResponseStatus(HttpStatus.Accepted)
    public String receive(@Valid @RequestBody AlertRequest alert){
        return "Received " + alert.eventId();
    }
}
