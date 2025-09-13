package com.griffintech.signlang_backend.controller;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.griffintech.signlang_backend.service.PythonService;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000") // Allow React
public class SignController {

@PostMapping("/predict")
public Map<String, String> predict(@RequestBody Map<String, String> request) {
        String base64Image = request.get("image");

        // Forward to Python ML service
        String prediction = PythonService.callPredict(base64Image);

        return Map.of("prediction", prediction);
    }
}