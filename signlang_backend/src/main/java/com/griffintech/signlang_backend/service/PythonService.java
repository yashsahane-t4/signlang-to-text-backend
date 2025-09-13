package com.griffintech.signlang_backend.service;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

public class PythonService {
    public static String callPredict(String base64Image) {
        RestTemplate rest = new RestTemplate();
        String url = "http://localhost:5000/predict";

        Map<String, String> body = Map.of("image", base64Image);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body);

        ResponseEntity<Map> response = rest.postForEntity(url, entity, Map.class);

        return (String) response.getBody().get("prediction");
    }
}
