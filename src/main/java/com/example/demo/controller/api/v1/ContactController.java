package com.example.demo.controller;

import com.example.demo.dto.ContactRequest;
import com.example.demo.service.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/contact")
public class ContactController {

    private final MailService mailService;

    public ContactController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, String>> submitContact(@RequestBody ContactRequest request) {
        mailService.sendContactMail(request);
        return ResponseEntity.ok(Map.of("message", "문의가 정상적으로 접수되었습니다."));
    }
}
