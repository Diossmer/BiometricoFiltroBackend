package com.nexus.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/kyc")
public class KycController {

    public static class KycRequest {
        public String imageBase64;
        public String sessionId;
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> validate(@RequestBody(required = false) KycRequest request) {
        // En el MVP real calcularemos el score. Por ahora simulamos la respuesta exitosa.
        Map<String, Object> response = new HashMap<>();
        response.put("status", "APPROVED");
        response.put("score", 0.98);
        response.put("message", "Identidad verificada por NEXUS Edge");
        response.put("sessionId", request != null && request.sessionId != null ? request.sessionId : UUID.randomUUID().toString());
        return ResponseEntity.ok(response);
    }
}
