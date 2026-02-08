package com.rabbitMQ.controller;

import com.rabbitMQ.publisher.RabbitMQPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    @Autowired
    private RabbitMQPublisher publisher;

    @GetMapping("/publish")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message) {
        publisher.sendMessage(message);
return ResponseEntity.ok("Message sent to rabbitMQ");
    }


    @GetMapping
    public ResponseEntity<String> getHello() {

        return ResponseEntity.ok("Hello");
    }
}
