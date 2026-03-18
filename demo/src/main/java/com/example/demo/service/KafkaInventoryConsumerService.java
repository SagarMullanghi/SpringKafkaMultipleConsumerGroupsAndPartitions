package com.example.demo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaInventoryConsumerService {

    @KafkaListener(topics = "orders", groupId = "${spring.kafka.consumer.group-one-id}")
    public void consume(String message) {
        System.out.println("Inventory received: " + message);
    }
}