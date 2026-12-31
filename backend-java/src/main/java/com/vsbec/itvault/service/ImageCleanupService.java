package com.vsbec.itvault.service;

import com.vsbec.itvault.integration.CloudinaryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ImageCleanupService {

    private static final Logger log = LoggerFactory.getLogger(ImageCleanupService.class);
    private final CloudinaryService cloudinaryService;

    public ImageCleanupService(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    public Map<String, Object> runCleanupDryRun() {
        log.info("Image cleanup check executed (cloudinary_configured={})", cloudinaryService.isConfigured());
        return Map.of(
                "status", "COMPLETED",
                "cloudinary_configured", cloudinaryService.isConfigured(),
                "purged", 0
        );
    }
}
