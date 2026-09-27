package com.seacode.contact.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${app.notification.email}")
    private String companyEmail;

    public void sendContactNotification(String name, String email, String phone, String message) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(companyEmail);
            msg.setSubject("New Contact Enquiry from " + name);
            msg.setText(
                    "You have a new contact enquiry:\n\n" +
                            "Name: " + name + "\n" +
                            "Email: " + email + "\n" +
                            "Phone: " + phone + "\n" +
                            "Message: " + message
            );
            mailSender.send(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}