package com.gatekeeper.api_history_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/get")
    public ResponseEntity<String> check() {
        return ResponseEntity.ok("8083 is on work");
    }
}
