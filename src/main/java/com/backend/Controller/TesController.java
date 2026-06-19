package com.backend.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://127.0.0.1:5500")
class TesController {
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from Spring Boot");
    }
    @PostMapping("/data")
    public Map<String, String> saveData(@RequestBody Map<String, String> body) {
        return Map.of(
                "status", "success",
                "name", body.get("name")
        );
    }

}
