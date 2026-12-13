package com.bptn.weatherapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import com.bptn.weatherapp.jpa.User;
import com.bptn.weatherapp.provider.ResourceProvider;
import com.bptn.weatherapp.security.JwtService;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
	@Value("${spring.mail.username}")
	private String emailFrom;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private ResourceProvider provider;
	@Autowired
	private TemplateEngine templateEngine;
	@Autowired
	private JavaMailSender javaMailSender;

	private void sendEmail(User user, String clientParam, String templateName, String emailSubject, long expiration) {
		try {
			// Create a context object to hold email data
			Context context = new Context();
			context.setVariable("user", user);
			context.setVariable("client", provider.getClientUrl());
			context.setVariable("param", clientParam);
			context.setVariable("token", jwtService.generateJwtToken(user.getUsername(), expiration));
			// Process the email HTML template
			String process = templateEngine.process(templateName, context);
			// Create a MimeMessage object for the email
			MimeMessage mimeMessage = javaMailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
			// Set email details
			helper.setFrom(emailFrom, "WeatherApp - Obsidi Academy");
			helper.setTo(user.getEmailId());
			helper.setSubject(emailSubject);
			helper.setText(process, true);
			// Send the email
			javaMailSender.send(mimeMessage);
			// Log success
			logger.debug("Verification email sent to: {}", user.getEmailId());
		} catch (Exception e) {
			// Log error
			logger.error("Error sending email to user: {}", user.getUsername(), e);
		}
	}

	@Async
	public void sendVerificationEmail(User user) {
		sendEmail(user, provider.getClientVerifyParam(), "verify_email",
				String.format("Welcome %s %s", user.getFirstName(), user.getLastName()),
				provider.getClientVerifyExpiration());
	}

	@Async
	public void sendResetPasswordEmail(User user) {

		this.sendEmail(user, this.provider.getClientResetParam(), "reset_password", "Reset your password",
				this.provider.getClientResetExpiration());
	}
}
