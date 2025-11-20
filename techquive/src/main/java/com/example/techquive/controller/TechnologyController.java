package com.example.techquive.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.techquive.repository.TechnologyRepository;



@Controller
public class TechnologyController {
    private final TechnologyRepository repo;
    public TechnologyController(TechnologyRepository r){ this.repo = r; }

    @GetMapping("/technology-selection")
    public String showTechPage(Model model){
        model.addAttribute("techList", repo.findAll());
        return "technology-selection"; // Thymeleaf page
    }
}
