package com.advising.planner.controller;

import com.advising.planner.model.User;
import com.advising.planner.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

/**
 * Controller for student portal pages.
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    private final UserService userService;

    public StudentController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        User currentUser = userService.getByEmail(principal.getName());
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("pageTitle", "Student Hub");
        model.addAttribute("activePage", "dashboard");
        return "student/dashboard";
    }
}
