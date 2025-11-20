package com.example.techquive.service;
	import org.springframework.stereotype.Service;

import com.example.techquive.model.Question;
import com.example.techquive.model.Result;
import com.example.techquive.model.Technology;
import com.example.techquive.model.User;
import com.example.techquive.repository.QuestionRepository;
import com.example.techquive.repository.ResultRepository;
import com.example.techquive.repository.TechnologyRepository;
import com.example.techquive.repository.UserRepository;
import com.example.techquive.util.PdfGenerator;

import java.util.List;
import java.util.Map;

	@Service
	public class TestService {

		    private final QuestionRepository questionRepo;
		    private final ResultRepository resultRepo;
		    private final UserRepository userRepo;
		    private final TechnologyRepository techRepo;
		    private final EmailService emailService;

		    public TestService(QuestionRepository q, ResultRepository r, UserRepository u, TechnologyRepository t, EmailService e){
		        this.questionRepo = q; this.resultRepo = r; this.userRepo = u; this.techRepo = t; this.emailService = e;
		    }

		    // answers: map questionId -> "A"/"B"/"C"/"D"
		    public Result evaluateAndSend(String username, Long techId, Map<Long, String> answers) throws Exception {
		    	System.out.println(" Hello Jaanaki-------------------------------");
		       // User user = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
		    	User user = userRepo.findByUsernameIgnoreCase(username)
		    	        .orElseThrow(() -> new RuntimeException("User not found"));

		        Technology tech = techRepo.findById(techId).orElseThrow(() -> new RuntimeException("Tech not found"));
		        List<Question> questions = questionRepo.findRandomByTechnology(techId, org.springframework.data.domain.PageRequest.of(0, 30)).getContent();

		        int correct = 0, incorrect = 0, unanswered = 0;
		        for (Question q : questions) {
		            String ans = answers.get(q.getId());
		            System.out.println("USER ANSWER ========== " + ans);
		            System.out.println("CORRECT ANSWER ============== " + q.getCorrectAnswer());

		            if (ans == null || ans.trim().isEmpty()) {
		                unanswered++;
		            } else if (ans.trim().equalsIgnoreCase(q.getCorrectAnswer().trim())) {
		                correct++;
		            } else {
		                incorrect++;
		            }
		        }


		        Result result = new Result();
		        result.setUser(user);
		        result.setTechnology(tech);
		        result.setCorrect(correct);
		        result.setIncorrect(incorrect);
		        result.setUnanswered(unanswered);
		        result.setTotalScore(correct);
		        resultRepo.save(result);

		        // Generate PDF bytes
		        byte[] pdf = PdfGenerator.generateResultPdf(result);
		        // Send email with attachment
		        emailService.sendPdf(user.getEmail(), "Your Test Result", "Please find attached your test result PDF.", pdf, "Result.pdf");

		        return result;
		    }

			

		}



