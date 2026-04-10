package kz.enu.vtrestapi;

import kz.enu.vtrestapi.models.User;
import kz.enu.vtrestapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @EventListener(ContextRefreshedEvent.class)
    public void init() {
        userRepository.findByUsername("admin").ifPresent(userRepository::delete);

        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@hotel.local");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole("ROLE_ADMIN");
        admin.setEmailVerified(true);
        admin.setVerificationCode(null);
        userRepository.save(admin);
        System.out.println("Admin created: admin / admin123");
    }
}
