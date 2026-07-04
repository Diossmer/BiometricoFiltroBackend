package com.nexus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login() {
        // Por ahora para el MVP, generamos un token "falso" para simular
        Map<String, String> response = new HashMap<>();
        response.put("token", "nexus-mvp-jwt-token-12345");
        response.put("status", "SUCCESS");
        return ResponseEntity.ok(response);
    }
}
