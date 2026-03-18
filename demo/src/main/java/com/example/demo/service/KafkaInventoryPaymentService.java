package com.example.demo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaInventoryPaymentService {

    @KafkaListener(topics = "orders", groupId = "${spring.kafka.consumer.group-two-id}")
    public void consume(String message) {
        System.out.println("Payment received: " + message);
    }
}