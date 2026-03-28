package com.kamalika.companionwatch.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RiskController {

    @GetMapping("/")
    public String home() {
        return "CompanionWatch backend is running 🚀";
    }

    @GetMapping("/risk/summary")
    public String riskSummary() {
        return "Pet owner check-in OK. No risk detected.";
    }
}
