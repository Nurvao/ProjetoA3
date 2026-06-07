package com.ia.ollama.controller;

import com.ia.ollama.service.OllamaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/link")
@CrossOrigin(origins = "*")
public class LinkController {

    @Autowired
    private OllamaService ollamaService;

    @PostMapping("/validar")
    public Map<String, Object> validar(@RequestBody Map<String, String> body) {

        String url = body.get("url");

        if (url == null || url.isBlank()) {
            return Map.of(
                    "url", "",
                    "status", "ERRO",
                    "risco", 0,
                    "analiseIA", "URL inválida"
            );
        }

        boolean suspeito = url.contains("http://")
                || url.contains(".com.org")
                || url.contains("bit.ly")
                || url.contains("login");

        int risco = suspeito ? 80 : 10;
        String status = suspeito ? "ALTO" : "BAIXO";

        String respostaIA;

        try {
            respostaIA = ollamaService.analisarLink(url);
        } catch (Exception e) {
            respostaIA = "IA indisponível no momento";
        }

        return Map.of(
                "url", url,
                "status", status,
                "risco", risco,
                "analiseIA", respostaIA
        );
    }
}