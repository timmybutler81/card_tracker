package com.example.cardtracker.support.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RemoteJsonFetcher {

    private final RestTemplate restTemplate;

    public RemoteJsonFetcher(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String fetchJson(String url) {
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        return response.getBody();
    }
}