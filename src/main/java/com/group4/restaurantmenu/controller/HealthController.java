package com.group4.restaurantmenu.controller;

import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    public HealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public Map<String, String> apiHealth() {
        return Map.of(
                "application", "Group 4 Restaurant Menu API",
                "status", "running");
    }

    @GetMapping("/database")
    public ResponseEntity<Map<String, String>> databaseHealth() {
        try {
            String databaseName = jdbcTemplate.queryForObject(
                    "SELECT current_database()", String.class);
            return ResponseEntity.ok(Map.of(
                    "database", databaseName == null ? "unknown" : databaseName,
                    "status", "connected"));
        } catch (DataAccessException exception) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                    "status", "not connected",
                    "message", "Check the PostgreSQL service, database URL, username and password."));
        }
    }
}
