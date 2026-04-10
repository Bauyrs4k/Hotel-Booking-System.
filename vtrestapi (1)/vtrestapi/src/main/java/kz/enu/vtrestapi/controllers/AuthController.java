package kz.enu.vtrestapi.controllers;

import kz.enu.vtrestapi.models.User;
import kz.enu.vtrestapi.repository.UserRepository;
import kz.enu.vtrestapi.services.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.SecureRandom;

@Controller
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final EmailService emailService;
    private final SecureRandom secureRandom = new SecureRandom();

    public AuthController(UserRepository repo, PasswordEncoder encoder, EmailService emailService) {
        this.repo = repo;
        this.encoder = encoder;
        this.emailService = emailService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model) {
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            model.addAttribute("error", "Пользователь с таким логином уже существует.");
            return "register";
        }
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error", "Пользователь с таким email уже существует.");
            return "register";
        }

        String verificationCode = String.format("%06d", secureRandom.nextInt(1_000_000));
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        user.setEmailVerified(false);
        user.setVerificationCode(verificationCode);
        repo.save(user);

        emailService.sendRegistrationCode(user.getEmail(), user.getUsername(), verificationCode);
        return "redirect:/register/verify?email=" + user.getEmail();
    }

    @GetMapping("/register/verify")
    public String verifyPage(@RequestParam(required = false) String email, Model model) {
        model.addAttribute("email", email);
        return "verify-code";
    }

    @PostMapping("/register/verify")
    public String verifyCode(@RequestParam String email,
                             @RequestParam String code,
                             Model model) {
        return repo.findByEmailAndVerificationCode(email, code)
                .map(user -> {
                    user.setEmailVerified(true);
                    user.setVerificationCode(null);
                    repo.save(user);
                    return "redirect:/login?confirmed";
                })
                .orElseGet(() -> {
                    model.addAttribute("email", email);
                    model.addAttribute("error", "Неверный код подтверждения.");
                    return "verify-code";
                });
    }
}
