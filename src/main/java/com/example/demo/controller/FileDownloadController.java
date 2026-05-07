package com.example.demo.controller;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Controller responsible for secure file downloads.
 * Provides an endpoint to retrieve files from a configured base directory.
 */
@RestController
@RequestMapping("/api/files")
public class FileDownloadController {

    // Base directory where downloadable files are stored.
    // In a real application this would be injected via @Value.
    private static final String BASE_DIR = "/var/app/files";

    /**
     * Downloads a file by its name.
     *
     * @param filename the name of the file to download (user-supplied)
     * @return ResponseEntity containing the file content or an error status
     */
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadFile(@RequestParam("filename") String filename) {
        // SACUFORGE-FINDING: CWE-22
        // Path traversal vulnerability: user input is directly concatenated into the file path
        // without proper validation or canonicalization checks.
        Path filePath = Paths.get(BASE_DIR, filename);

        // Attempt to open the file
        try {
            if (!Files.exists(filePath) || Files.isDirectory(filePath)) {
                return ResponseEntity.notFound().build();
            }

            FileInputStream fileInputStream = new FileInputStream(filePath.toFile());
            InputStreamResource resource = new InputStreamResource(fileInputStream);

            // Determine content type (optional, could be generic)
            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filePath.getFileName().toString() + "\"")
                    .body(resource);
        } catch (FileNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}