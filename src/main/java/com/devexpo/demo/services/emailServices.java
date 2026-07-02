package com.devexpo.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class emailServices {

    @Autowired
    JavaMailSender mailSender;
   public void sendVerificationLinkToEmail(String email,String token) {
   
  

    String link = "http://localhost:3000/verify-email?token=" + token;
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(email);
    message.setSubject("job portal Application - verify your email");
    message.setText("Click the link to verify: " + link);
    mailSender.send(message);
   }
}
