package com.ia.ollama.controller;

import dev.langchain4j.model.chat.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class OllamaController {

    ChatModel chatModel;

    public  OllamaController(ChatModel chatModel){
        this.chatModel = chatModel;
    }

    @GetMapping
    public String chat(@RequestParam String mensagem){
        return chatModel.chat(mensagem);
    }
}
