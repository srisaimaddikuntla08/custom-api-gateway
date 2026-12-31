package com.gatekeeper.api_management_service.service;


import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthResponse {

    private final JdbcTemplate jdbcTemplate;

    public String getHealthRespnse(){

        String databaseHealth = "stopped";

        Integer value = jdbcTemplate.queryForObject("SELECT 1", Integer.class);

        if(Integer.valueOf(1).equals(value)){

            databaseHealth = "run";
        }
        return databaseHealth;
    }
}
