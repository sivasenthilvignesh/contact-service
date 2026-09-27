package com.seacode.contact.controller;

import com.seacode.contact.dto.ContactDTO;
import com.seacode.contact.entity.Contact;
import com.seacode.contact.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired private ContactService service;

    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody ContactDTO dto) {
        Contact saved = service.save(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/health")
    public String health() { return "Contact Service OK"; }
}