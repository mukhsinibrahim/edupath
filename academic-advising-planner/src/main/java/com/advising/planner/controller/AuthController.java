package com.advising.planner.controller;

import com.advising.planner.dto.StudentRegistrationDto;
import com.advising.planner.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Handles root routing, login page rendering, and student-only registration.
 */
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home(Authentication authentication) {
        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            for (GrantedAuthority authority : authentication.getAuthorities()) {
                String role = authority.getAuthority();
                if ("ROLE_ADMIN".equals(role)) {
                    return "redirect:/admin/dashboard";
                }
                if ("ROLE_ADVISOR".equals(role)) {
                    return "redirect:/advisor/dashboard";
                }
                if ("ROLE_STUDENT".equals(role)) {
                    return "redirect:/student/dashboard";
                }
            }
        }
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        if (!model.containsAttribute("registrationDto")) {
            model.addAttribute("registrationDto", new StudentRegistrationDto());
        }
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @Valid @ModelAttribute("registrationDto") StudentRegistrationDto registrationDto,
            BindingResult bindingResult,
            Model model) {

        if (registrationDto.getEmail() != null
                && !registrationDto.getEmail().isBlank()
                && userService.existsByEmail(registrationDto.getEmail())) {
            bindingResult.rejectValue("email", "email.duplicate", "An account with this email already exists.");
        }

        if (registrationDto.getPassword() != null
                && registrationDto.getConfirmPassword() != null
                && !registrationDto.getPassword().equals(registrationDto.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch", "Passwords do not match.");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            userService.registerStudent(registrationDto);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("registrationError", ex.getMessage());
            return "register";
        }

        return "redirect:/login?registered";
    }
}
