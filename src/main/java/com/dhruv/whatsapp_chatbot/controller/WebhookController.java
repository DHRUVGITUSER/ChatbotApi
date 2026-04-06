package com.dhruv.whatsapp_chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.dhruv.whatsapp_chatbot.model.MessageRequest;
import com.dhruv.whatsapp_chatbot.model.MessageResponse;
import com.dhruv.whatsapp_chatbot.service.ChatService;

@RestController

@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private ChatService chatService; 

    @PostMapping
    public MessageResponse receiveMessage(@RequestBody MessageRequest request) {

        System.out.println("Incoming message: " + request.getMessage());

        String reply = chatService.getReply(request.getMessage());

        return new MessageResponse(reply);
    }
}
