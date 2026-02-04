package com.example.demo.service;

import com.example.demo.dto.ContactRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    @Value("${mail.from}")
    private String from;

    @Value("${mail.to}")
    private String to;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactMail(ContactRequest request) {
        String subject = "[홈페이지 문의] " + request.name() + " - " + request.type();

        String mailBody = String.format(
                "새로운 홈페이지 문의가 도착했습니다.\n\n" +
                "1. 문의자 성함: %s\n" +
                "2. 문의자 회신 메일: %s\n" +
                "3. 문의 유형: %s\n" +
                "4. 상세 내용:\n%s\n\n" +
                "--- 본 메일은 davidhealth_backend 시스템에서 자동 발송되었습니다 ---",
                request.name(),
                request.email(),
                request.type(),
                request.message()
        );

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setReplyTo(request.email());
        message.setSubject(subject);
        message.setText(mailBody);

        mailSender.send(message);
    }
}
