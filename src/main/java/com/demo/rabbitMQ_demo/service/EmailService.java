package com.demo.rabbitMQ_demo.service;

import com.demo.rabbitMQ_demo.producer.EmailPayload;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void send(EmailPayload payload) throws Exception {

        String template = Files.readString(
                new ClassPathResource("templates/email-template.html").getFile().toPath(),
                StandardCharsets.UTF_8
        );

        template = template.replace("{{message}}", payload.getBody());

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(payload.getEmail());
        helper.setSubject(payload.getSubject());
        helper.setText(template, true);

        mailSender.send(message);

        System.out.println("📧 Email sent → " + payload.getEmail());
    }
}
