package com.majeed.chat.service;

import com.majeed.chat.data.model.ChatMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final SimpMessageSendingOperations messagingTemplate;

    public KafkaConsumerService(SimpMessageSendingOperations messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(topicPattern = "chat-.*", groupId = "chat-consumer-group")
    public void consume(ChatMessage chatMessage, @org.springframework.messaging.handler.annotation.Header(org.springframework.kafka.support.KafkaHeaders.RECEIVED_TOPIC) String topic) {
        String roomId = topic.substring("chat-".length());
        messagingTemplate.convertAndSend("/topic/chat/" + roomId, chatMessage);
    }
}
