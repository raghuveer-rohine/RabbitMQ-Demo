package com.rabbitMQ.consumer;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@ExtendWith(OutputCaptureExtension.class)
class RabbitMQConsumerTest {

    private final RabbitMQConsumer consumer = new RabbitMQConsumer();

    @Test
    void consumeLogsReceivedMessage(CapturedOutput output) {
        String payload = "hello-world";

        consumer.consume(payload);

        Assertions.assertThat(output.getOut())
                .contains("Message received: " + payload);
    }
}


