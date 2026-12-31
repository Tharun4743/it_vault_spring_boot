package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final String brevoApiKey;
    private final String senderEmail;
    private final String senderName;
    private final RestClient restClient;

    public EmailService(
            @Value("${BREVO_API_KEY:}") String brevoApiKey,
            @Value("${BREVO_SENDER_EMAIL:noreply@vsbec.edu.in}") String senderEmail,
            @Value("${BREVO_SENDER_NAME:VSBEC IT Vault}") String senderName) {
        this.brevoApiKey = brevoApiKey;
        this.senderEmail = senderEmail;
        this.senderName = senderName;
        this.restClient = RestClient.create();
    }

    public boolean isConfigured() {
        return brevoApiKey != null && !brevoApiKey.isBlank();
    }

    public boolean sendEmail(String toEmail, String toName, String subject, String htmlContent) {
        if (!isConfigured()) {
            log.warn("BREVO_API_KEY is not configured; skipping email to {}", toEmail);
            return false;
        }
        int attempts = 0;
        while (attempts < 2) {
            attempts++;
            try {
                restClient.post()
                        .uri("https://api.brevo.com/v3/smtp/email")
                        .header("api-key", brevoApiKey)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of(
                                "sender", Map.of("email", senderEmail, "name", senderName),
                                "to", List.of(Map.of("email", toEmail, "name", toName == null ? toEmail : toName)),
                                "subject", subject,
                                "htmlContent", htmlContent
                        ))
                        .retrieve()
                        .toBodilessEntity();
                return true;
            } catch (Exception ex) {
                log.error("Brevo send attempt {} failed for {}: {}", attempts, toEmail, ex.getMessage());
            }
        }
        return false;
    }

    public boolean sendOtpEmail(String toEmail, String toName, String otpCode, String purpose) {
        String subject = "VSBEC IT Vault — Verification Code (" + purpose + ")";
        String html = "<p>Hello " + (toName == null ? "User" : toName) + ",</p>"
                + "<p>Your verification code for <strong>" + purpose + "</strong> is:</p>"
                + "<h2 style=\"letter-spacing:4px;\">" + otpCode + "</h2>"
                + "<p>This code expires in 10 minutes.</p>";
        return sendEmail(toEmail, toName, subject, html);
    }

    public boolean sendDeadlineAlertEmail(String toEmail, String toName, String taskTitle, String deadline) {
        String subject = "VSBEC IT Vault — Upcoming Deadline: " + taskTitle;
        String html = "<p>Hello " + (toName == null ? "Student" : toName) + ",</p>"
                + "<p>This is a reminder that task <strong>" + taskTitle + "</strong> is due on <strong>"
                + deadline + "</strong>.</p><p>Please submit your proof before the deadline.</p>";
        return sendEmail(toEmail, toName, subject, html);
    }
}
