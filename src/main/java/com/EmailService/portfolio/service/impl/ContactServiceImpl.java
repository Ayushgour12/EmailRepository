package com.EmailService.portfolio.service.impl;

import com.EmailService.portfolio.entities.ContactMessage;
import com.EmailService.portfolio.repository.ContactMessageRepository;
import com.EmailService.portfolio.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    @Autowired
    private EmailServiceImpl emailServiceImpl;

    @Override
    public void saveAndSend(ContactMessage contactMessage) {
        // 1. Save to database
        contactMessageRepository.save(contactMessage);

        // 2. Send email
        emailServiceImpl.sendContactEmail(contactMessage);
    }
}
