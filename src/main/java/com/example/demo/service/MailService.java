package com.example.demo.service;

import com.example.demo.dto.ContactRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

@Service
public class MailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    @Value("${mail.from}")
    private String from;

    @Value("${mail.to}")
    private String to;

    public MailService(JavaMailSender mailSender, SpringTemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendContactMail(ContactRequest request) throws MessagingException {
        Context context = new Context();
        context.setVariable("name", request.name());
        context.setVariable("email", request.email());
        context.setVariable("type", request.type());
        context.setVariable("message", request.message());

        String htmlBody = templateEngine.process("mail/contact", context);

        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
        try {
            helper.setFrom(from, "데이비드 헬스팀");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        helper.setTo(to);
        helper.setReplyTo(request.email());
        helper.setSubject("[홈페이지 문의] " + request.name() + " - " + request.type());
        helper.setText(htmlBody, true);
        helper.addInline("logo", new ClassPathResource("static/images/logo.png"), "image/png");

        mailSender.send(mimeMessage);
    }
}
