package com.majeed.chat.controller;

import com.majeed.chat.data.model.ChatMessage;
import com.majeed.chat.service.KafkaProducerService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final KafkaProducerService producerService;
    private final SimpMessageSendingOperations messagingTemplate;

    public ChatController(KafkaProducerService producerService, SimpMessageSendingOperations messagingTemplate) {
        this.producerService = producerService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat/{roomId}/sendMessage")
    public void sendMessage(@DestinationVariable String roomId, @Payload ChatMessage chatMessage) {
        producerService.sendMessage("chat-" + roomId, chatMessage);
    }

    @MessageMapping("/chat/{roomId}/addUser")
    public void addUser(@DestinationVariable String roomId, @Payload ChatMessage chatMessage) {
        messagingTemplate.convertAndSend("/topic/chat/" + roomId, chatMessage);
    }
}