package com.demo.rabbitMQ_demo.consumer;

import com.demo.rabbitMQ_demo.producer.EmailPayload;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.demo.rabbitMQ_demo.config.RabbitMQConfig.DEAD_QUEUE;

@Service
public class DeadConsumer {

    @RabbitListener(queues = DEAD_QUEUE)
    public void receiveDead(EmailPayload payload) {
        System.out.println("❌ DLQ → " + payload.getEmail());
    }
}
