package com.rabbitMQ.config;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;

class RabbitMQConfigTest {

    private final RabbitMQConfig config = new RabbitMQConfig();

    @Test
    void queueBeanHasExpectedName() {
        Queue queue = config.queue();

        Assertions.assertThat(queue.getName()).isEqualTo("queue1");
    }

    @Test
    void exchangeBeanHasExpectedName() {
        TopicExchange exchange = config.exchange();

        Assertions.assertThat(exchange.getName()).isEqualTo("exchange1");
    }

    @Test
    void bindingConnectsQueueAndExchangeWithRoutingKey() {
        Binding binding = config.binding();

        Assertions.assertThat(binding.getDestination()).isEqualTo("queue1");
        Assertions.assertThat(binding.getExchange()).isEqualTo("exchange1");
        Assertions.assertThat(binding.getRoutingKey()).isEqualTo("binding_key_1");
    }
}


