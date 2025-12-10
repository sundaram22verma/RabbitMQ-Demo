package com.demo.rabbitMQ_demo.producer;

import lombok.Data;

@Data
public class EmailPayload {

    private String email;
    private String subject;
    private String body;

    public EmailPayload() {}

    public EmailPayload(String email, String subject, String body) {
        this.email = email;
        this.subject = subject;
        this.body = body;
    }
}
