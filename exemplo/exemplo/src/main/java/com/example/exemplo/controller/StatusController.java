package com.example.exemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatusController {

    // GET /status → rota pública que diz se a API está no ar
    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of("status", "online");
    }
}