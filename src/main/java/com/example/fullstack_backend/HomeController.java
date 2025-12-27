package com.example.fullstack_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "fullstack-backend is running (dev profile).";
    }

    @GetMapping("/api/health")
    public String health() {
        return "UP";
    }
}
