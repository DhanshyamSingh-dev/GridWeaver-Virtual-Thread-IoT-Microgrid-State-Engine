
package com.gridweaver.gridweaver.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> checkHealth() {

        return Map.of(
            "project", "GridWeaver",
            "status", "UP",
            "message", "GridWeaver Backend is Running Successfully"
        );
    }
}
