package edu.nerzon.backend_course.config;

import edu.nerzon.backend_course.entity.Role;
import edu.nerzon.backend_course.entity.User;
import edu.nerzon.backend_course.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class AdminInitializer {
    @Bean
    public CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder encoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setAge(30);
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                admin.setRegisteredAt(LocalDateTime.now());
                userRepository.save(admin);
            }
        };
    }
}
