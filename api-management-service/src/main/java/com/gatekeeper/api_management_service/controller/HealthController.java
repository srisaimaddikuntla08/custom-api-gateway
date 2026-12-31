package com.gatekeeper.api_management_service.controller;


import com.gatekeeper.api_management_service.service.HealthResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {


    private final HealthResponse healthService;

    public HealthController(HealthResponse healthResponse){

        this.healthService = healthResponse;
    }

    @GetMapping("/get")
    public ResponseEntity<String> check(){

        return ResponseEntity.ok(healthService.getHealthRespnse());
    }

}
