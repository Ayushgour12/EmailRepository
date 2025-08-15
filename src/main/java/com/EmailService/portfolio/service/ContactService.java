package com.EmailService.portfolio.service;

import com.EmailService.portfolio.entities.ContactMessage;

public interface ContactService {
    void saveAndSend(ContactMessage contactMessage);
}
