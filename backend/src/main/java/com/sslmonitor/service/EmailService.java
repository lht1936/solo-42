package com.sslmonitor.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendExpiryAlert(String to, String domain, long daysUntilExpiry) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("SSL Certificate Expiry Alert: " + domain);
            message.setText("Warning: The SSL certificate for " + domain +
                    " will expire in " + daysUntilExpiry + " days.\n\n" +
                    "Please renew the certificate as soon as possible to avoid service disruption.");
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}
