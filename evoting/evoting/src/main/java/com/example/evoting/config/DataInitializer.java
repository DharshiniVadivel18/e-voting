package com.example.evoting.config;

import com.example.evoting.model.User;
import com.example.evoting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User(
                    "admin",
                    "admin",
                    "System Administrator",
                    "admin@evoting.com", // ADDED EMAIL
                    "000000000000",
                    "0000000000",
                    "ADMIN001",
                    "System Address",
                    User.UserRole.ADMIN
            );
            admin.setVerified(true);
            userRepository.save(admin);
            System.out.println("Default admin user created: username=admin, password=admin");
        }
    }
}