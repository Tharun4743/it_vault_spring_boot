package com.vsbec.itvault.integration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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

    public CloudinaryService(
            @Value("${app.integrations.cloudinary.cloud-name:}") String cloudName,
            @Value("${app.integrations.cloudinary.api-key:}") String apiKey) {
        this.cloudName = cloudName;
        this.apiKey = apiKey;
    }

    public boolean isConfigured() {
        return cloudName != null && !cloudName.isBlank() && apiKey != null && !apiKey.isBlank();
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
