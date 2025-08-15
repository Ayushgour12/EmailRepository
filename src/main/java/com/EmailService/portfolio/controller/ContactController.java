package com.EmailService.portfolio.controller;

import com.EmailService.portfolio.entities.ContactMessage;
import com.EmailService.portfolio.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<String> receiveMessage(@RequestBody ContactMessage contactMessage) {
        contactService.saveAndSend(contactMessage);
        return ResponseEntity.ok("Message stored and sent successfully!");
    }
}
