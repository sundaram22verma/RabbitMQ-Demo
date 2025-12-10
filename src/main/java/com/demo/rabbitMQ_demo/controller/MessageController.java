package com.demo.rabbitMQ_demo.controller;

import com.demo.rabbitMQ_demo.producer.EmailPayload;
import com.demo.rabbitMQ_demo.producer.EmailProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class MessageController {

    private final EmailProducer producer;

    public MessageController(EmailProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String sendEmail() {

        String[] emails = {
                "XYZ@gmail.com",
                "ABC@gmail.com"
        };

        for (String e : emails) {
            producer.sendEmail(new EmailPayload(
                    e,
                    "Spring Boot RabbitMQ Email Demo",
                    "This is a test email sent using RabbitMQ queue + template!"
            ));
        }

        return "Emails queued successfully!";
    }
}
