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

    @Test
    void generatesSignedUploadParamsWhenConfigured() {
        CloudinaryService service = new CloudinaryService("demo-cloud", "12345", "secret-key");
        var params = service.generateSignedUploadParams("submissions", 1700000000L);
        assertEquals(true, params.get("configured"));
        assertEquals("demo-cloud", params.get("cloud_name"));
        assertEquals("12345", params.get("api_key"));
        assertEquals("submissions", params.get("folder"));
        assertEquals(1700000000L, params.get("timestamp"));
        assertEquals("d9d6b0d2044148a776c79a61d322fef87e515226", params.get("signature"));
    }

    @Test
    void returnsGracefulFallbackWhenSigningCredentialsMissing() {
        CloudinaryService service = new CloudinaryService("", "", "");
        var params = service.generateSignedUploadParams("");
        assertEquals(false, params.get("configured"));
        assertEquals("itvault", params.get("folder"));
        assertEquals("", params.get("signature"));
    }
}
