package com.rabbitMQ.publisher;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RabbitMQPublisherTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private RabbitMQPublisher publisher;

    @Test
    void sendMessageUsesExpectedExchangeAndRoutingKey() {
        String message = "test-message";

        publisher.sendMessage(message);

        verify(rabbitTemplate).convertAndSend("exchange1", "binding_key_1", message);
    }
}


