package com.example.carserviceapp.carevent.controller;

import com.example.carserviceapp.model.RefuelEvent;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class RefuelController {
    private static final Logger log = LoggerFactory.getLogger(RefuelController.class);

    @PostMapping("/refuel")
    public ResponseEntity<Void> refuel(@Valid @RequestBody RefuelEvent body,
                                       HttpServletRequest req) {
        var when = Optional.ofNullable(body.at()).orElse(Instant.now());
        var ip = req.getRemoteAddr();
        log.info("Refuel event: ip={}, odometerKm={}, fuelLiters={}, at={}",
                ip, body.odometerKm(), body.fuelLiters(), when);
        return ResponseEntity.accepted().build();
    }


    @GetMapping("/ping")
    public String ping() {
        return "ok";
    }
}
