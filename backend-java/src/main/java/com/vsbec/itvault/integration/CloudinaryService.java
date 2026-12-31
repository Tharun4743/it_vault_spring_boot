package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@Service
public class CloudinaryService {

    private static final Logger log = LoggerFactory.getLogger(CloudinaryService.class);
    private static final Set<String> ALLOWED_TYPES = Set.of(
            "image/png", "image/jpeg", "image/webp", "application/pdf"
    );
    private static final long MAX_BYTES = 10 * 1024 * 1024L;

    private final String cloudName;
    private final String apiKey;
    private final String apiSecret;

    public CloudinaryService(String cloudName, String apiKey) {
        this(cloudName, apiKey, "");
    }

    @Autowired
    public CloudinaryService(
            @Value("${app.integrations.cloudinary.cloud-name:}") String cloudName,
            @Value("${app.integrations.cloudinary.api-key:}") String apiKey,
            @Value("${app.integrations.cloudinary.api-secret:}") String apiSecret) {
        this.cloudName = cloudName;
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
    }

    public boolean isConfigured() {
        return cloudName != null && !cloudName.isBlank() && apiKey != null && !apiKey.isBlank();
    }

    public Map<String, Object> generateSignedUploadParams(String folder) {
        return generateSignedUploadParams(folder, Instant.now().getEpochSecond());
    }

    Map<String, Object> generateSignedUploadParams(String folder, long timestamp) {
        String targetFolder = (folder == null || folder.isBlank()) ? "itvault" : folder.trim();
        Map<String, Object> params = new LinkedHashMap<>();
        params.put("folder", targetFolder);
        params.put("timestamp", timestamp);

        if (!isConfigured() || apiSecret == null || apiSecret.isBlank()) {
            log.warn("Cloudinary signing credentials are not fully configured; returning unsigned fallback metadata");
            params.put("configured", false);
            params.put("signature", "");
            return params;
        }

        String toSign = "folder=" + targetFolder + "&timestamp=" + timestamp + apiSecret;
        params.put("configured", true);
        params.put("cloud_name", cloudName);
        params.put("api_key", apiKey);
        params.put("signature", sha1Hex(toSign));
        return params;
    }

    private String sha1Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-1 algorithm unavailable", e);
        }
    }

    public void validateFile(String contentType, long sizeBytes) {
        if (contentType == null || !ALLOWED_TYPES.contains(contentType.toLowerCase())) {
            throw new IllegalArgumentException("Unsupported file type: " + contentType);
        }
        if (sizeBytes <= 0 || sizeBytes > MAX_BYTES) {
            throw new IllegalArgumentException("File size must be between 1 byte and 10 MB");
        }
        if (!isConfigured()) {
            log.warn("Cloudinary credentials are not configured");
        }
    }
}
