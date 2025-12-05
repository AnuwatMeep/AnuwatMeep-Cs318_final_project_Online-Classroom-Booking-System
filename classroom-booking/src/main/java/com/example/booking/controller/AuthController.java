package com.example.booking.controller;

import com.example.booking.model.Admin;
import com.example.booking.model.Role;
import com.example.booking.model.Student;
import com.example.booking.model.Teacher;
import com.example.booking.model.User;
import com.example.booking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new Student()); // Default to Student for form binding
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") Student student, @RequestParam("roleType") String roleType) {
        User newUser;
        if ("TEACHER".equals(roleType)) {
            newUser = new Teacher();
            newUser.setUsername(student.getUsername());
            newUser.setPassword(student.getPassword());
            // Set other teacher specific fields if needed
        } else if ("ADMIN".equals(roleType)) {
            newUser = new Admin();
            newUser.setUsername(student.getUsername());
            newUser.setPassword(student.getPassword());
        } else {
            // Validate Student ID
            if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
                return "redirect:/register?error=Student ID is required for students";
            }
            newUser = student; // It's already a student
        }

        try {
            userService.registerUser(newUser);
            return "redirect:/login?success";
        } catch (Exception e) {
            return "redirect:/register?error=" + e.getMessage();
        }
    }
}
