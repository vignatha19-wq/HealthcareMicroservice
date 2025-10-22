package com.example.healthcare.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClaimController {

    @GetMapping("/claims")
    public String getClaims() {
        return "Healthcare claim processing service is active.";
    }
}
