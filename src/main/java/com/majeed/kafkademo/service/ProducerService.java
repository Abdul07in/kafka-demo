package com.majeed.kafkademo.service;

import com.majeed.kafkademo.data.dto.Orders;
import org.springframework.kafka.core.KafkaTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, String message) {
        kafkaTemplate.send(topic, message);
    }

    public void sendMessage(String topic, Orders order) {
        try {
            String json = objectMapper.writeValueAsString(order);
            sendMessage(topic, json);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize Orders", e);
        }
    }
}
