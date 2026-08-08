package com.portfolio.backend.service;

import com.portfolio.backend.dto.ContactRequest;
import com.portfolio.backend.dto.ContactResponse;
import com.portfolio.backend.model.ContactMessage;
import com.portfolio.backend.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    private final ContactMessageRepository repository;
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String notifyAddress;

    public ContactService(ContactMessageRepository repository, JavaMailSender mailSender) {
        this.repository = repository;
        this.mailSender = mailSender;
    }

    public ContactResponse save(ContactRequest request) {
        ContactMessage entity = new ContactMessage();
        entity.setName(request.name());
        entity.setEmail(request.email());
        entity.setMessage(request.message());

        ContactMessage saved = repository.save(entity);
        notifyMe(saved);

        return new ContactResponse(saved.getId(), "received");
    }

    private void notifyMe(ContactMessage message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(notifyAddress);
        mail.setSubject("Portfolio contact: " + message.getName());
        mail.setText("From: " + message.getName() + " <" + message.getEmail() + ">\n\n" + message.getMessage());
        mailSender.send(mail);
    }
}