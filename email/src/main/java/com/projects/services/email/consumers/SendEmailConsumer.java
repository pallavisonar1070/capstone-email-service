package com.projects.services.email.consumers;

import com.projects.services.email.dtos.SendEmailDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class SendEmailConsumer {
    private ObjectMapper objectMapper;

    public SendEmailConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    @KafkaListener(topics = "sendEmail", groupId = "emailService")
    public void consume(String message) throws Exception{
        System.out.println(message);
        System.out.println("Consumer");
        SendEmailDto emailDto = objectMapper.readValue(message, SendEmailDto.class);
        System.out.println("Received Email : " + emailDto.getEmailId());
        System.out.println("Received message: " + emailDto.getMessage());
    }

}
