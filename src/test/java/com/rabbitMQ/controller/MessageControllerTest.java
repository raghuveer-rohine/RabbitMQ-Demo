package com.rabbitMQ.controller;

import com.rabbitMQ.publisher.RabbitMQPublisher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MessageController.class)
class MessageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RabbitMQPublisher publisher;

    @Test
    void sendMessagePublishesAndReturnsOk() throws Exception {
        mockMvc.perform(get("/publish").param("message", "hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Message sent to rabbitMQ"));

        verify(publisher).sendMessage("hello");
    }

    @Test
    void getHelloReturnsGreeting() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello"));
    }
}


