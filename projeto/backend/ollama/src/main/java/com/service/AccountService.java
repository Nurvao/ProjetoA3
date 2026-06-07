package com.service;

import com.entity.account.Account;
import com.ia.ollama.service.OllamaService;
import com.repositories.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    @Autowired
    private OllamaService ollamaService;

    public Map<String, Object> analisar(String url) {

        Optional<Account> linkExistente = repository.findByUrl(url);

        if (linkExistente.isPresent()) {

            Account existente = linkExistente.get();

            Map<String, Object> response = new HashMap<>();
            response.put("url", existente.getUrl());
            response.put("status", existente.getStatus());
            response.put("risco", existente.getRisco());
            response.put("analiseIA", existente.getAnaliseIA());
            response.put("origem", "BANCO_DE_DADOS");

            return response;
        }

        boolean suspeito = url.contains("http://")
                || url.contains("bit.ly")
                || url.contains("login")
                || url.contains("free")
                || url.contains("ganhe");

        int risco = suspeito ? 85 : 10;

        String status = suspeito ? "ALTO" : "BAIXO";

        String respostaIA;

        try {
            respostaIA = ollamaService.analisarLink(url);
        } catch (Exception e) {
            respostaIA = "IA indisponível no momento";
        }

        Account novo = new Account(url, status, risco, respostaIA);

        repository.save(novo);

        Map<String, Object> response = new HashMap<>();
        response.put("url", url);
        response.put("status", status);
        response.put("risco", risco);
        response.put("analiseIA", respostaIA);
        response.put("origem", "IA");

        return response;
    }
}