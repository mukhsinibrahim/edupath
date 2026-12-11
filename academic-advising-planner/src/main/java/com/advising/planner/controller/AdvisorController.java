package com.advising.planner.controller;

import com.advising.planner.model.Role;
import com.advising.planner.model.User;
import com.advising.planner.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

/**
 * Controller for academic advisor workspace pages.
 */
@Controller
@RequestMapping("/advisor")
public class AdvisorController {

    private final UserService userService;

    public AdvisorController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        User currentUser = userService.getByEmail(principal.getName());
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("studentCount", userService.countByRole(Role.STUDENT));
        model.addAttribute("pageTitle", "Advisor Workspace");
        model.addAttribute("activePage", "dashboard");
        return "advisor/dashboard";
    }
}
