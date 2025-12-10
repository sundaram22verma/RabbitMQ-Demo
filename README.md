
# 📧 Spring Boot RabbitMQ Email Demo (with DLQ)

This project demonstrates how to use **Spring Boot + RabbitMQ** to send emails asynchronously using a **queue-based architecture** with **Dead Letter Queue (DLQ)** support.

RabbitMQ is installed and running locally on the machine.

---

## 🚀 Features

- ✅ Asynchronous email processing using RabbitMQ
- ✅ Topic Exchange with Routing Key
- ✅ Dead Letter Exchange (DLX) & Dead Letter Queue (DLQ)
- ✅ JSON message serialization
- ✅ Email sending using JavaMailSender
- ✅ Failure handling via DLQ
- ✅ Clean layered architecture (Producer, Consumer, Service)

---

## 🧱 Architecture Overview

```

REST API
|
v
Producer → Exchange → Queue → Consumer → Email Service
|
v
Dead Letter Exchange → DLQ

```

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring AMQP (RabbitMQ)
- RabbitMQ (Local Installation)
- Java Mail Sender (SMTP – Gmail)
- Lombok
- Maven

---

## 📂 Project Structure

```

src/main/java/com/demo/rabbitMQ_demo
├── config
│   └── RabbitMQConfig.java
├── consumer
│   ├── EmailConsumer.java
│   └── DeadConsumer.java
├── controller
│   └── MessageController.java
├── producer
│   ├── EmailProducer.java
│   └── EmailPayload.java
├── service
│   └── EmailService.java
├── RabbitMqDemoApplication.java

src/main/resources
├── templates
│   └── email-template.html
└── application.properties

````

---

## 🔁 RabbitMQ Configuration

### Exchanges
- **Main Exchange:** `email.exchange`
- **Dead Letter Exchange:** `email.dead.exchange`

### Queues
- **Main Queue:** `email.queue`
- **Dead Letter Queue:** `email.dead.queue`

### Routing Keys
- `email.routing`
- `email.dead.routing`

---

## ⚙️ application.properties

```properties
spring.application.name=rabbitMQ-demo

# RabbitMQ
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
spring.amqp.deserialization.trust.packages=com.demo.rabbitMQ_demo

# Mail Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
````

> ⚠️ **Important:**
> For Gmail, use an **App Password**, not your regular Gmail password.

---

## 📮 REST API Endpoint

### Send Emails to Queue

**POST**

```
http://localhost:8080/api/email/send
```

✅ This endpoint sends two emails to RabbitMQ:

* `XYZ@gmail.com`
* `ABC@gmail.com`

---

## 🧪 Sample Logs

### Producer

```
📤 Sent → XYZ@gmail.com
📤 Sent → ABC@gmail.com
```

### Consumer

```
📩 Received → XYZ@gmail.com
📧 Email sent → XYZ@gmail.com
```

### Dead Letter Queue

```
❌ DLQ → ABC@gmail.com
```

(Messages land in DLQ if email sending fails)

---

## ☠️ Dead Letter Queue (DLQ) Behavior

A message is routed to the **DLQ** when:

* Consumer throws an exception
* Email sending fails
* Message is rejected or not acknowledged

The `DeadConsumer` listens to the DLQ and logs failed emails.

---

## ▶️ How to Run

### 1️⃣ Start RabbitMQ (already installed locally)

```bash
rabbitmq-server
```

(Optional UI: [http://localhost:15672](http://localhost:15672)
Username: `guest`, Password: `guest`)

---

### 2️⃣ Run Spring Boot Application

```bash
mvn spring-boot:run
```

OR run:

```
RabbitMqDemoApplication.java
```

---

### 3️⃣ Call the API

```bash
POST http://localhost:8080/api/email/send
```

---

## 📄 Email Template

```html
<html>
<body>
<h2>Hello,</h2>
<p>This is a notification email.</p>

<p><b>{{message}}</b></p>

<p>Thank you,<br>Team</p>
</body>
</html>
```

---

## ✅ Summary

* ✔ RabbitMQ handles message queuing
* ✔ Spring Boot handles business logic
* ✔ Email sending is asynchronous
* ✔ Failures are safely routed to DLQ
* ✔ Clean, production-ready architecture

---

## 🤝 Future Improvements

* Retry mechanism with TTL
* Message acknowledgment modes
* Queue monitoring with RabbitMQ UI
* Persistence with database logging
* Dockerize RabbitMQ & App

---

## 🧑‍💻 Author

**Spring Boot RabbitMQ Email Demo**

Happy Coding! 🚀


