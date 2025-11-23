package com.macroforge.policyengine.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class CoreapiClient {

    private final WebClient client = WebClient.create("http://core-api:8080");

    public String fetchCoreapi(String id) {
        return client.get()
                .uri("/v2/coreapi/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
