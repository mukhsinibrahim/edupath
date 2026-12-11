package com.advising.planner.config;

import com.advising.planner.model.Role;
import com.advising.planner.model.User;
import com.advising.planner.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds default demo accounts on application startup if they do not already exist.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedAdmin();
        seedAdvisor();
        seedStudent();
    }

    private void seedAdmin() {
        String email = "admin@portal.edu";
        if (!userRepository.existsByEmail(email)) {
            User admin = new User(
                    "Portal Administrator",
                    email,
                    passwordEncoder.encode("admin123"),
                    Role.ADMIN
            );
            userRepository.save(admin);
        }
    }

    private void seedAdvisor() {
        String email = "advisor@portal.edu";
        if (!userRepository.existsByEmail(email)) {
            User advisor = new User(
                    "Dr. Sarah Jenkins",
                    email,
                    passwordEncoder.encode("advisor123"),
                    Role.ADVISOR
            );
            advisor.setDepartment("Computer Science");
            userRepository.save(advisor);
        }
    }

    private void seedStudent() {
        String email = "student@portal.edu";
        if (!userRepository.existsByEmail(email)) {
            User student = new User(
                    "Alex Rivera",
                    email,
                    passwordEncoder.encode("student123"),
                    Role.STUDENT
            );
            student.setRegistrationNumber("CS-2026-001");
            student.setProgram("BSc Computer Science");
            student.setCurrentYear(2);
            userRepository.save(student);
        }
    }
}
