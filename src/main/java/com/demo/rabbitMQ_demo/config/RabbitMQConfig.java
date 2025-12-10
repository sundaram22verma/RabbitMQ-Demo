package com.demo.rabbitMQ_demo.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    //Queue : It is basically used to store the messages.
    //Exchange : Exchange receives messages from the producer and on behalf of the routing key, it sent the messages to the respective queues.
    //Routing Key : It is a key which is used by exchange to send the message to the respective queue.
    //Binding : Binding is a link between exchange and queue using routing key.

    // Main queue
    public static final String EMAIL_EXCHANGE = "email.exchange";
    public static final String EMAIL_ROUTING_KEY = "email.routing";
    public static final String EMAIL_QUEUE = "email.queue";

    // Dead letter queue
    public static final String DEAD_EXCHANGE = "email.dead.exchange";
    public static final String DEAD_ROUTING_KEY = "email.dead.routing";
    public static final String DEAD_QUEUE = "email.dead.queue";

    // JSON converter is basically used to convert the message to JSON format
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // Main exchange
    @Bean
    public TopicExchange emailExchange() {
        return new TopicExchange(EMAIL_EXCHANGE);
    }

    // Dead exchange
    @Bean
    public TopicExchange deadExchange() {
        return new TopicExchange(DEAD_EXCHANGE);
    }

    // Main email queue + connect to DLQ
    @Bean
    public Queue emailQueue() {
        return QueueBuilder.durable(EMAIL_QUEUE)
                .withArgument("x-dead-letter-exchange", DEAD_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", DEAD_ROUTING_KEY)
                .build();
    }

    // DLQ queue
    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(DEAD_QUEUE).build();
    }

    // Bind main queue → exchange
    @Bean
    public Binding emailBinding() {
        return BindingBuilder.bind(emailQueue())
                .to(emailExchange())
                .with(EMAIL_ROUTING_KEY);
    }

    // Bind DLQ → DLX
    @Bean
    public Binding deadBinding() {
        return BindingBuilder.bind(deadLetterQueue())
                .to(deadExchange())
                .with(DEAD_ROUTING_KEY);
    }
}
