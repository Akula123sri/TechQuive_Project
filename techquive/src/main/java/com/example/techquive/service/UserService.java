package com.example.techquive.service;
import org.springframework.stereotype.Service;

import com.example.techquive.model.User;
import com.example.techquive.repository.UserRepository;

import java.util.Random;

	@Service
	public class UserService {
		
		    private final UserRepository userRepo;
		    private final EmailService emailService;

		    public UserService(UserRepository userRepo, EmailService emailService) {
		        this.userRepo = userRepo; this.emailService = emailService;
		    }

		    public User register(String username, String email, Long techId) {
		        if (userRepo.findByUsernameIgnoreCase(username).isPresent()) throw new RuntimeException("Username exists");
		        if (userRepo.findByEmail(email).isPresent()) throw new RuntimeException("Email exists");
		        User u = new User();
		        u.setUsername(username);
		        u.setEmail(email);
		        u.setSelectedTechnologyId(techId);
		        return userRepo.save(u);
		    }

		    private String generateOtp() {
		        int v = 100000 + new Random().nextInt(900000);
		        return String.valueOf(v);
		    }

//		    public void sendOtp(String username) throws Exception {
//		        User u = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
//		        String otp = generateOtp();
//		        u.setOtp(otp);
//		        userRepo.save(u);
//		        emailService.sendSimple(u.getEmail(), "Your OTP Code", "Your OTP is: " + otp);
//		    }
		    public void sendOtp(String username) throws Exception {
		        User u = userRepo.findByUsernameIgnoreCase(username).orElseThrow(() -> new RuntimeException("User not found"));
		        String otp = generateOtp();
		        u.setOtp(otp);
		        userRepo.save(u);
		        
		        System.out.println(">>> Sending OTP to: " + u.getEmail() + " | OTP: " + otp); // ADD THIS
		        emailService.sendSimple(u.getEmail(), "Your OTP Code", "Your OTP is: " + otp);
		        System.out.println(">>> Email sending request completed");
		    }


		    public boolean verifyOtp(String username, String otp) {
		        User u = userRepo.findByUsernameIgnoreCase(username).orElseThrow(() -> new RuntimeException("User not found"));
		        if (u.getOtp() != null && u.getOtp().equals(otp)) {
		            u.setOtp(null);
		            userRepo.save(u);
		            return true;
		        }
		        return false;
		    }

		    public String getEmail(String username) {
		        return userRepo.findByUsernameIgnoreCase(username).orElseThrow(() -> new RuntimeException("User not found")).getEmail();
		    }
		}

	  


