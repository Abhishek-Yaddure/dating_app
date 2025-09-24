package com.example.dating_app.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpHeaders;
import java.util.List;
import java.util.Map;

@Service
public class EmbeddingService {

    private final RestTemplate restTemplate;

    public EmbeddingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public float[] generateEmbedding(String text) {

        Map<String, String> request = Map.of("text", text);
        Map<String, Object> response = restTemplate.postForObject(
                "http://localhost:8000/embedding", request, Map.class);

        List<Double> embeddingList = (List<Double>) response.get("embedding");

        float[] result = new float[embeddingList.size()];
        for (int i = 0; i < embeddingList.size(); i++) {
            result[i] = embeddingList.get(i).floatValue();
        }
        return result;
    }
}
