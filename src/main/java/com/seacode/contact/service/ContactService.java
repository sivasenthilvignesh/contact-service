package com.seacode.contact.service;

import com.seacode.contact.dto.ContactDTO;
import com.seacode.contact.entity.Contact;
import com.seacode.contact.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired private ContactRepository repo;
    @Autowired private ExcelService excelService;
    @Autowired private EmailService emailService;

    public Contact save(ContactDTO dto) {
        Contact c = new Contact();
        c.setName(dto.getName());
        c.setEmail(dto.getEmail());
        c.setPhone(dto.getPhone());
        c.setSubject(dto.getSubject());
        c.setMessage(dto.getMessage());

        Contact saved = repo.save(c);
        excelService.appendContact(saved);
        emailService.sendContactNotification(
                saved.getName(), saved.getEmail(), saved.getPhone(), saved.getMessage()
        );
        return saved;
    }
}