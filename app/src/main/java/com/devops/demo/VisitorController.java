
package com.devops.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Map;

@RestController
public class VisitorController {

    private final JdbcTemplate jdbcTemplate;

    public VisitorController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/")
    public Map<String, Object> home() {

        jdbcTemplate.update(
            "INSERT INTO visitors(message) VALUES (?)",
            "Docker Compose deployment successful"
        );

        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visitors",
            Integer.class
        );

        return Map.of(
            "message", "Welcome to Java Docker Compose!",
            "database", "Connected",
            "total_visits", count
        );
    }
}
