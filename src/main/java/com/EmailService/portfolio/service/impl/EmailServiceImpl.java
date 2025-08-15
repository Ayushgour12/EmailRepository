package com.EmailService.portfolio.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.EmailService.portfolio.entities.ContactMessage;

@Service
public class EmailServiceImpl {
    @Autowired
    private JavaMailSender mailSender;

    public void sendContactEmail(ContactMessage contactMessage) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("aaayushgour12@gmail.com");
        message.setTo("aaayushgour12@gmail.com"); // yahi pe ayega message
        message.setSubject("New Portfolio Contact Message from " + contactMessage.getName());
        message.setText("Name: " + contactMessage.getName() + "\nEmail: " + contactMessage.getEmail() + "\n\nMessage:\n" + contactMessage.getMessage());

        mailSender.send(message);
    }
}
