package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class Judge0Service {

    private static final Logger log = LoggerFactory.getLogger(Judge0Service.class);

    private final String baseUrl;
    private final String apiKey;
    private final RestClient restClient;

    public Judge0Service(
            @Value("${app.integrations.judge0.base-url}") String baseUrl,
            @Value("${app.integrations.judge0.api-key:}") String apiKey) {
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.restClient = RestClient.create();
    }

    public boolean isConfigured() {
        return apiKey != null && !apiKey.isBlank();
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> executeCode(String sourceCode, int languageId, String stdin) {
        if (!isConfigured()) {
            return Map.of("error", "JUDGE0_API_KEY is not configured", "configured", false);
        }
        try {
            return restClient.post()
                    .uri(baseUrl + "/submissions?base64_encoded=false&wait=true")
                    .header("X-RapidAPI-Key", apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                            "source_code", sourceCode,
                            "language_id", languageId,
                            "stdin", stdin == null ? "" : stdin
                    ))
                    .retrieve()
                    .body(Map.class);
        } catch (Exception ex) {
            log.error("Judge0 execution error: {}", ex.getMessage());
            return Map.of("error", "Code execution failed: " + ex.getMessage());
        }
    }
}
