package com.majeed.kafkademo.service;

import com.majeed.kafkademo.data.dto.Orders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(ConsumerService.class);

    @KafkaListener(topics = "orders", groupId = "spring-boot-consumer")
    public void consume(Orders order) {
        logger.info("Received new order - ID: {}, Product: {}, Status: {}",
                order.getOrderId(),
                order.getProductId(),
                order.getStatus());
        
        // Add business logic processing here based on order status
        switch(order.getStatus().toLowerCase()) {
            case "new":
                logger.info("Processing new order #{}", order.getOrderId());
                break;
            case "completed":
                logger.info("Order #{} has been completed", order.getOrderId());
                break;
            case "cancelled":
                logger.warn("Order #{} was cancelled", order.getOrderId());
                break;
            default:
                logger.warn("Order #{} has unknown status: {}", 
                    order.getOrderId(), order.getStatus());
        }
    }
}
