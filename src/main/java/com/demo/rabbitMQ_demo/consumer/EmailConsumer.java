package com.demo.rabbitMQ_demo.consumer;

import com.demo.rabbitMQ_demo.producer.EmailPayload;
import com.demo.rabbitMQ_demo.service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.demo.rabbitMQ_demo.config.RabbitMQConfig.EMAIL_QUEUE;

@Service
public class EmailConsumer {

    private final EmailService emailService;

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = EMAIL_QUEUE)
    public void receiveEmail(EmailPayload payload) throws Exception {
        System.out.println("📩 Received → " + payload.getEmail());
        emailService.send(payload);
    }
}
