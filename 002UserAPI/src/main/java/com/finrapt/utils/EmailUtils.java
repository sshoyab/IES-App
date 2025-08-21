package com.finrapt.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtils {
	
	@Autowired
	private JavaMailSender mailSender;
	
	public Boolean sendEmail(String to, String subject, String body) {
		
		Boolean isSent = false;
		
		try {
			
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
			
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(body, isSent);
			
			mailSender.send(mimeMessage);
			
			isSent = true;
			
		}catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
		return isSent;
		
	}

}
