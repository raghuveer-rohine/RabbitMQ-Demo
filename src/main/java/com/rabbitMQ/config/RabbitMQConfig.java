package com.rabbitMQ.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Spring bean for rabbit mq queue
    @Bean
    public Queue queue() {
        return new Queue("queue1");
    }

    //Exchange
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange("exchange1");
    }

    //routing
    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queue()).to(exchange()).with(
                "binding_key_1");
    }

    //Connection Factory
    //RabbitTemplate
    //RabbitAdmin
    // All these three will be autoconfigured by spring when autowired wherever necessary.
}
