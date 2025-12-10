package com.demo.rabbitMQ_demo.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.demo.rabbitMQ_demo.config.RabbitMQConfig.*;

@Service
public class EmailProducer {

    // Create a RabbitTemplate instance
    private final RabbitTemplate rabbitTemplate;

    public EmailProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendEmail(EmailPayload payload) {
        rabbitTemplate.convertAndSend(EMAIL_EXCHANGE, EMAIL_ROUTING_KEY, payload);
        System.out.println("📤 Sent → " + payload.getEmail());
    }
}
