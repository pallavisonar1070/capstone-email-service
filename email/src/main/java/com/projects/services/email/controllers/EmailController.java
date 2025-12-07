package com.projects.services.email.controllers;

import com.projects.services.email.dtos.SendEmailDto;
import com.projects.services.email.producers.SendMailProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("email")
public class EmailController {
    private final SendMailProducer sendMailProducer;

    public EmailController(SendMailProducer sendMailProducer) {
        this.sendMailProducer = sendMailProducer;
    }

    @PostMapping("/send")
    public String sendEmail(@RequestBody SendEmailDto message){
        return sendMailProducer.sendMail(message);
    }

    @GetMapping("/hello")
    public String sendEmail(){
        return "hello";
    }
}
