package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class TelegramService {

    private static final Logger log = LoggerFactory.getLogger(TelegramService.class);

    private final String botToken;
    private final String groupChatId;
    private final RestClient restClient;

    public TelegramService(
            @Value("${app.integrations.telegram.bot-token:}") String botToken,
            @Value("${app.integrations.telegram.group-chat-id:}") String groupChatId) {
        this.botToken = botToken;
        this.groupChatId = groupChatId;
        this.restClient = RestClient.create();
    }

    public boolean isConfigured() {
        return botToken != null && !botToken.isBlank();
    }

    public String formatDailySummary(long openTasks, long pendingReview, long verified) {
        return "<b>VSBEC IT Vault — Daily Summary</b>\n"
                + "Open Tasks: " + openTasks + "\n"
                + "Pending Review: " + pendingReview + "\n"
                + "Verified Submissions: " + verified;
    }

    public String formatDeadlineAlert(String taskTitle, String deadline) {
        return "<b>Deadline Alert</b>\nTask: " + taskTitle + "\nDue: " + deadline;
    }

    public boolean sendMessage(String chatId, String text) {
        if (!isConfigured()) {
            log.warn("Telegram bot token is not configured; skipping notification");
            return false;
        }
        String target = (chatId != null && !chatId.isBlank()) ? chatId : groupChatId;
        if (target == null || target.isBlank()) {
            return false;
        }
        try {
            String url = "https://api.telegram.org/bot" + botToken + "/sendMessage";
            restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("chat_id", target, "text", text, "parse_mode", "HTML"))
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (Exception ex) {
            log.error("Failed to send Telegram message (non-fatal): {}", ex.getMessage());
            return false;
        }
    }
}
