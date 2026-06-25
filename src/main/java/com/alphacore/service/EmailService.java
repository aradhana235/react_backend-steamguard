package com.alphacore.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // =========================
    // SEND OTP
    // =========================
    public void sendOtp(String toEmail, String otp) {

        System.out.println("=================================");
        System.out.println("SENDING OTP TO = " + toEmail);
        System.out.println("OTP = " + otp);
        System.out.println("=================================");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("SteamGuard - One Time Password (OTP)");

        message.setText(
                "Dear User,\n\n" +
                "Your One-Time Password (OTP) for SteamGuard login is:\n\n" +
                "OTP: " + otp + "\n\n" +
                "This OTP is valid for 5 minutes and can only be used once.\n\n" +
                "Alphacore Technologies");

        mailSender.send(message);
    }

    // =========================
    // SEND CUSTOM EMAIL
    // =========================
    public void sendEmail(
            String toEmail,
            String subject,
            String body
    ) {

        System.out.println("=================================");
        System.out.println("SENDING EMAIL TO = " + toEmail);
        System.out.println("SUBJECT = " + subject);
        System.out.println("=================================");

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}