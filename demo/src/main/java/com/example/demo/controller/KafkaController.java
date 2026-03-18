package com.example.demo.controller;

import com.example.demo.service.KafkaProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducerService producerService;

    public KafkaController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String orderId, @RequestParam String message) {
        producerService.sendOrder(orderId, message);
        return "Message sent to Kafka";
    }
}
