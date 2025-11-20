package com.example.techquive.controller;


import com.example.techquive.model.Question;
import com.example.techquive.service.QuestionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService s) {
        this.service = s;
    }

    /**
     * Get 30 questions for the selected technology and show test page
     */
    @GetMapping("/start")
    public String getQuestions(@RequestParam String username,
                               @RequestParam Long techId,
                               Model model) {
        List<Question> questions = service.get30Random(techId);
        model.addAttribute("username", username);
        model.addAttribute("techId", techId);
        model.addAttribute("questions", questions);

        return "test"; // Thymeleaf test.html page
    }
}



