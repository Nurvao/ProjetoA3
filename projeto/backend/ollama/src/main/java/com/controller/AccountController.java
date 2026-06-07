package com.controller;

import com.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/link")
@CrossOrigin(origins = "*")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/validar")
    public Map<String, Object> validar(@RequestBody Map<String, String> body) {

        String url = body.get("url");

        return service.analisar(url);
    }
}