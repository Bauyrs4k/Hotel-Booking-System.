package kz.enu.vtrestapi.controllers;

import kz.enu.vtrestapi.services.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public String send(@RequestParam String to,
                       @RequestParam(defaultValue = "Hello") String subject,
                       @RequestParam(defaultValue = "Test message") String text) {
        emailService.sendEmail(to, subject, text);
        return "Email sent";
    }
}
