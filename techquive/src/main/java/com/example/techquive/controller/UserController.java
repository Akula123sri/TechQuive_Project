package com.example.techquive.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import com.example.techquive.model.Question;
import com.example.techquive.service.QuestionService;
import com.example.techquive.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService s) {
        this.userService = s;
    }

    // Home page
    @GetMapping("/")
    public String showHomePage() {
        return "index";
    }

    // Register page
    @GetMapping("/register-page")
    public String showRegisterPage() {
        return "register";
    }

    // Login page
    @GetMapping("/login-page")
    public String showLoginPage() {
        return "login";
    }

    // Technology selection page
    @GetMapping("/tech-select")
    public String showTechnologySelectionPage(@RequestParam String username, Model model) {
        model.addAttribute("username", username);
        return "tech-select";
    }


    // Register user
    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           Model model) {
        userService.register(username, email, null);
        model.addAttribute("username", username);
        return "otp-verification"; // Go to OTP page
    }

    // Request OTP
    @PostMapping("/request-otp")
    public String requestOtp(@RequestParam String username, Model model) throws Exception {
        userService.sendOtp(username);
        model.addAttribute("username", username);
        return "otp-verification";
    }

    // Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String username,
                            @RequestParam String otp,
                            Model model) {
        boolean ok = userService.verifyOtp(username, otp);
        model.addAttribute("username", username);
        if (ok) {
            // ✅ Redirect to technology selection page
            return "redirect:/user/tech-select?username=" + username;
        } else {
            model.addAttribute("error", "Invalid OTP");
            return "otp-verification";
        }
    }
   


}
