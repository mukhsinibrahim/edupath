package com.advising.planner.controller;

import com.advising.planner.model.Role;
import com.advising.planner.model.User;
import com.advising.planner.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

/**
 * Controller for system administration pages.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        User currentUser = userService.getByEmail(principal.getName());
        List<User> users = userService.findAllUsers();

        model.addAttribute("currentUser", currentUser);
        model.addAttribute("totalStudents", userService.countByRole(Role.STUDENT));
        model.addAttribute("totalAdvisors", userService.countByRole(Role.ADVISOR));
        model.addAttribute("totalUsers", users.size());
        model.addAttribute("users", users);
        model.addAttribute("pageTitle", "System Administration");
        model.addAttribute("activePage", "dashboard");
        return "admin/dashboard";
    }
}
