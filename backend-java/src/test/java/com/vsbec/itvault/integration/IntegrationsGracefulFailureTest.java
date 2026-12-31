package com.vsbec.itvault.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntegrationsGracefulFailureTest {

    @Test
    void telegramHandlesMissingTokenGracefully() {
        TelegramService service = new TelegramService("", "");
        assertFalse(service.isConfigured());
        assertFalse(service.sendMessage("12345", "hello"));
    }

    @Test
    void judge0HandlesMissingApiKeyGracefully() {
        Judge0Service service = new Judge0Service("https://judge0-ce.p.rapidapi.com", "");
        assertFalse(service.isConfigured());
        var result = service.executeCode("print(1)", 71, "");
        assertEquals(false, result.get("configured"));
    }

    @Test
    void emailHandlesMissingApiKeyGracefully() {
        EmailService service = new EmailService("", "noreply@vsbec.edu.in", "VSBEC IT Vault");
        assertFalse(service.isConfigured());
        assertFalse(service.sendOtpEmail("test@example.com", "Test", "123456", "SIGNUP"));
    }
}
