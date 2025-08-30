package com.majeed.kafkademo.controller;


import com.majeed.kafkademo.data.dto.Orders;
import com.majeed.kafkademo.service.ProducerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {
    private final ProducerService producerService;

    public KafkaController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public String send(@RequestParam String message) {
        producerService.sendMessage("orders", message);
        return "Message sent: " + message;
    }

    @PostMapping("/publishOrder")
    public String sendOrder(
            @RequestParam("orderId") int orderId,
            @RequestParam("productId") int productId,
            @RequestParam("status") String status) {

        Orders order = new Orders(orderId, productId, status);
        producerService.sendMessage("orders", order);
        return "Order sent: " + order.toString();
    }
}