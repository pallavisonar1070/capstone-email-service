package com.projects.services.email.producers;

import com.projects.services.email.dtos.SendEmailDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class SendMailProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private ObjectMapper objectMapper;

    public SendMailProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public String sendMail(SendEmailDto emailMessage){

        kafkaTemplate.send("sendEmail", objectMapper.writeValueAsString(emailMessage));
        return "Email sent";
    }
}
