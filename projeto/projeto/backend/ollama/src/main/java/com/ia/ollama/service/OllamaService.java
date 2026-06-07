package com.ia.ollama.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OllamaService {

    private final String URL = "http://localhost:11434/api/generate";

    private static final boolean USAR_IA = false;

    public String analisarLink(String url) {

        if (!USAR_IA) {
            return "IA desativada temporariamente (Modo: Offline)";
        }

        RestTemplate restTemplate = new RestTemplate();

        String prompt = "Analise o seguinte link e diga se é suspeito ou phishing, explique o motivo: " + url;

        Map<String, Object> request = Map.of(
                "model", "llama3",
                "prompt", prompt,
                "stream", false
        );

        Map response = restTemplate.postForObject(
                URL,
                request,
                Map.class
        );

        return response.get("response").toString();
    }
}