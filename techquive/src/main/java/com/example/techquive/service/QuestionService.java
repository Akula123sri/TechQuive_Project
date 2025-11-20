package com.example.techquive.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.techquive.model.Question;
import com.example.techquive.repository.QuestionRepository;

import java.util.List;

	@Service
	public class QuestionService {
	    private final QuestionRepository questionRepo;
	    public QuestionService(QuestionRepository questionRepo) { this.questionRepo = questionRepo; }

	    public List<Question> get30Random(Long techId) {
	        return questionRepo.findRandomByTechnology(techId, PageRequest.of(0, 30)).getContent();
	    }
	}


