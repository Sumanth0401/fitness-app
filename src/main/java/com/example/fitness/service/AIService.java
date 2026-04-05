package com.example.fitness.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AIService {

    private final WebClient webClient;

    public AIService() {
        this.webClient = WebClient.builder()
                .baseUrl("http://localhost:11434")
                .build();
    }

    public String generatePlan(String goal, int weight, int age) {

        String prompt = "Generate a simple fitness plan";

        String response = webClient.post()
                .uri("/api/generate")
                .bodyValue("""
                {
                  "model": "llama3",
                  "prompt": "%s",
                  "stream": false
                }
                """.formatted(prompt))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return response;
    }
}