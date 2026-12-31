package com.vsbec.itvault.controller;

import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.integration.CloudinaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/upload")
public class UploadController {

    private final CloudinaryService cloudinaryService;

    public UploadController(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping("/poster")
    public ResponseEntity<Map<String, Object>> uploadPoster(@RequestParam("file") MultipartFile file) {
        try {
            cloudinaryService.validateFile(file.getContentType(), file.getSize());
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException(ex.getMessage());
        }
        return ResponseEntity.ok(Map.of(
                "validated", true,
                "filename", file.getOriginalFilename() == null ? "file" : file.getOriginalFilename(),
                "size", file.getSize(),
                "cloudinary_configured", cloudinaryService.isConfigured()
        ));
    }
}
