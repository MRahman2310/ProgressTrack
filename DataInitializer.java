package com.motiur.security;

import com.motiur.entity.User;
import com.motiur.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("motiur").isEmpty()) {
            User admin = new User();
            admin.setUsername("motiur");
            admin.setPassword(passwordEncoder.encode("motiur123"));
            admin.setRole("ADMIN");
            userRepository.save(admin);
            System.out.println("Default Admin Created: motiur / motiur123");
        }
    }
}