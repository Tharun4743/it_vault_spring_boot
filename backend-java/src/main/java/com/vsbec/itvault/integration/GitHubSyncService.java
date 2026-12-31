package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class GitHubSyncService {

    private static final Logger log = LoggerFactory.getLogger(GitHubSyncService.class);

    private final String githubToken;
    private final RestClient restClient;

    public GitHubSyncService(@Value("${GITHUB_TOKEN:}") String githubToken) {
        this.githubToken = githubToken;
        this.restClient = RestClient.create();
    }

    public boolean isConfigured() {
        return githubToken != null && !githubToken.isBlank();
    }

    public String extractUsername(String githubUrl) {
        if (githubUrl == null || githubUrl.isBlank()) return "";
        String cleaned = githubUrl.trim().replaceAll("/+$", "");
        int idx = cleaned.lastIndexOf('/');
        return idx >= 0 ? cleaned.substring(idx + 1) : cleaned;
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> fetchRecentEvents(String username) {
        if (username == null || username.isBlank()) {
            return List.of();
        }
        try {
            var req = restClient.get()
                    .uri("https://api.github.com/users/{username}/events/public?per_page=30", username)
                    .header("Accept", "application/vnd.github+json");
            if (isConfigured()) {
                req = req.header("Authorization", "Bearer " + githubToken);
            }
            List<Map<String, Object>> events = req.retrieve().body(List.class);
            return events == null ? List.of() : events;
        } catch (Exception ex) {
            log.error("GitHub sync failed for {}: {}", username, ex.getMessage());
            return List.of();
        }
    }

    public int countRecentPushCommits(String username) {
        int commits = 0;
        for (Map<String, Object> event : fetchRecentEvents(username)) {
            if ("PushEvent".equals(event.get("type"))) {
                Object payload = event.get("payload");
                if (payload instanceof Map<?, ?> map && map.get("size") instanceof Number n) {
                    commits += n.intValue();
                }
            }
        }
        return commits;
    }
}
