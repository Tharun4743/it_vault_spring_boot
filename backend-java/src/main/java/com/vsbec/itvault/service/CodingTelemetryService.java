package com.vsbec.itvault.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class CodingTelemetryService {

    private static final Logger log = LoggerFactory.getLogger(CodingTelemetryService.class);
    private final RestClient restClient = RestClient.create();

    public String extractLeetCodeUsername(String url) {
        if (url == null || url.isBlank()) return "";
        String cleaned = url.trim().replaceAll("/+$", "");
        int idx = cleaned.lastIndexOf('/');
        return idx >= 0 ? cleaned.substring(idx + 1) : cleaned;
    }

    public int calculateDelta(int previousSolved, int currentSolved) {
        return Math.max(0, currentSolved - previousSolved);
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> fetchLeetCodeStats(String username) {
        if (username == null || username.isBlank()) {
            return Map.of("error", "username is required");
        }
        String query = "query getUserProfile($username: String!) { matchedUser(username: $username) { username submitStats: submitStatsGlobal { acSubmissionNum { difficulty count } } } }";
        try {
            Map<String, Object> res = restClient.post()
                    .uri("https://leetcode.com/graphql")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("query", query, "variables", Map.of("username", username)))
                    .retrieve()
                    .body(Map.class);
            return res == null ? Map.of() : res;
        } catch (Exception ex) {
            log.warn("LeetCode GraphQL fetch failed for {}: {}", username, ex.getMessage());
            return Map.of("error", ex.getMessage(), "username", username);
        }
    }
}
