package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class Judge0Service {

    private static final Logger log = LoggerFactory.getLogger(Judge0Service.class);

    public static final Map<String, Integer> LANGUAGE_IDS = Map.of(
            "c", 50,
            "cpp", 54,
            "java", 62,
            "python", 71,
            "python3", 71,
            "javascript", 63
    );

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

    public int resolveLanguageId(String language) {
        if (language == null) return 71;
        return LANGUAGE_IDS.getOrDefault(language.toLowerCase().trim(), 71);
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
                            "source_code", sourceCode == null ? "" : sourceCode,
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

    public List<Map<String, Object>> runTestCases(String sourceCode, int languageId, List<Map<String, String>> testCases) {
        List<Map<String, Object>> results = new ArrayList<>();
        if (testCases == null) return results;
        for (Map<String, String> tc : testCases) {
            String input = tc.getOrDefault("input", "");
            String expected = tc.getOrDefault("expected", "").trim();
            Map<String, Object> exec = executeCode(sourceCode, languageId, input);
            String stdout = exec.get("stdout") == null ? "" : String.valueOf(exec.get("stdout")).trim();
            boolean passed = exec.get("error") == null && stdout.equals(expected);
            results.add(Map.of(
                    "input", input,
                    "expected", expected,
                    "actual", stdout,
                    "passed", passed,
                    "raw", exec
            ));
        }
        return results;
    }
}
