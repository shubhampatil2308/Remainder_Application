package com.reminder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("reminder-app@noreply.com");
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
            System.out.println("[Email] Successfully sent email to: " + to);
        } catch (Exception e) {
            System.err.println("[Email] CRITICAL ERROR: Failed to send email to " + to);
            System.err.println("[Email] Reason: " + e.getMessage());
            System.err.println("[Email] Hint: Check your SMTP settings in application.properties!");
        }
    }
}
