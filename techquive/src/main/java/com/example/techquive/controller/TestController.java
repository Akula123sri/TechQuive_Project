package com.example.techquive.controller;


import com.example.techquive.model.Result;
import com.example.techquive.service.TestService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/test")
public class TestController {

    private final TestService testService;

    public TestController(TestService s){ this.testService = s; }

    @PostMapping("/submit")
    public String submit(@RequestParam String username,
                         @RequestParam Long techId,
                         @RequestParam Map<String, String> allParams,
                         Model model) throws Exception {
    	 System.out.println(">>> Username from form: " + username);
    	    System.out.println(">>> TechId from form: " + techId);

        Map<Long, String> answers = allParams.entrySet().stream()
                .filter(e -> e.getKey().startsWith("q_"))
                .collect(Collectors.toMap(
                        e -> Long.parseLong(e.getKey().substring(2)),
                        Map.Entry::getValue
                ));

        Result result = testService.evaluateAndSend(username, techId, answers);
        model.addAttribute("result", result);
        return "result";
    }
}





