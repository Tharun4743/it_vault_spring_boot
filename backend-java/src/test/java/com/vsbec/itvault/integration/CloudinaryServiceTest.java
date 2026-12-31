package com.vsbec.itvault.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CloudinaryServiceTest {

    @Test
    void acceptsValidImageWithinLimit() {
        CloudinaryService service = new CloudinaryService("", "");
        assertDoesNotThrow(() -> service.validateFile("image/png", 1024));
        assertDoesNotThrow(() -> service.validateFile("application/pdf", 500_000));
    }

    @Test
    void rejectsUnsupportedFileType() {
        CloudinaryService service = new CloudinaryService("", "");
        assertThrows(IllegalArgumentException.class, () -> service.validateFile("application/x-msdownload", 1024));
    }

    @Test
    void rejectsOversizedFile() {
        CloudinaryService service = new CloudinaryService("", "");
        assertThrows(IllegalArgumentException.class, () -> service.validateFile("image/jpeg", 20 * 1024 * 1024L));
    }
}
