package com.example.demo.controller.api.v1;

import com.example.demo.dto.ContactRequest;
import com.example.demo.service.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.mail.MessagingException;
import java.util.Map;

@Controller
@RequestMapping("/api/v1/contact")
@CrossOrigin(origins = "http://ec2-13-125-234-200.ap-northeast-2.compute.amazonaws.com:8080")
public class ContactController {

    private final MailService mailService;

    public ContactController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping("/submit")
    @ResponseBody
    public ResponseEntity<Map<String, String>> submitContact(@RequestBody ContactRequest request) {
        try {
            mailService.sendContactMail(request);
            return ResponseEntity.ok(Map.of("message", "문의가 정상적으로 접수되었습니다."));
        } catch (MessagingException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "문의 접수 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요."));
        }
    }

    @GetMapping("/preview")
    public String previewMail(Model model) {
        model.addAttribute("preview", true);
        model.addAttribute("name", "홍길동");
        model.addAttribute("email", "test@example.com");
        model.addAttribute("type", "제품 문의");
        model.addAttribute("message", "데이비드헬스 서비스에 대해 알고 싶습니다.");
        return "mail/contact";
    }
}
