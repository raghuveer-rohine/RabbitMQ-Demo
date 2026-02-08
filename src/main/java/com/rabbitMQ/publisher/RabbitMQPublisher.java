package com.rabbitMQ.publisher;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    private static final Logger logger = LoggerFactory.getLogger(RabbitMQPublisher.class);
    public void sendMessage(String message) {
        logger.info(String.format("Message: "+message));
        rabbitTemplate.convertAndSend("exchange1", "binding_key_1", message);
    }

}
