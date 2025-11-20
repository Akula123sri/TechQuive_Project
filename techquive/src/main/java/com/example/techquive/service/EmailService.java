package com.example.techquive.service;

	import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
	import org.springframework.mail.javamail.MimeMessageHelper;
	import org.springframework.stereotype.Service;
	import jakarta.mail.internet.MimeMessage;

	@Service
	public class EmailService {
		
		    private final JavaMailSender mailSender;
		    public EmailService(JavaMailSender mailSender) { this.mailSender = mailSender; }

		    public void sendSimple(String to, String subject, String text) {
		        SimpleMailMessage message = new SimpleMailMessage();
		        message.setTo(to);
		        message.setSubject(subject);
		        message.setText(text);
		        message.setFrom("sreekanthakula777@gmail.com"); 
		        mailSender.send(message);
		    }

		    public void sendPdf(String to, String subject, String text, byte[] pdfBytes, String filename) throws Exception {
		        MimeMessage message = mailSender.createMimeMessage();
		        MimeMessageHelper helper = new MimeMessageHelper(message, true);
		        helper.setTo(to);
		        helper.setSubject(subject);
		        helper.setText(text);
		        helper.addAttachment(filename, new ByteArrayResource(pdfBytes));
		        mailSender.send(message);
		    }
		}

	


