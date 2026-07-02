package com.sajidh.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {

        return Map.of(
                "application", "Student Management API",
                "status", "Running",
                "swagger", "/swagger-ui/index.html",
                "version", "1.0.0"
        );
    }
}
