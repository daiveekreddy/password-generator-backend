package com.example.passwordgenerator.controller;

import com.example.passwordgenerator.service.PasswordService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/password")
@CrossOrigin(origins = "http://localhost:3000")
public class PasswordController {

    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @GetMapping("/generate")
    public Map<String, String> generatePassword(
            @RequestParam(defaultValue = "12") int length) {

        return Map.of(
                "password",
                passwordService.generatePassword(length)
        );
    }
}
