package com.roadresq.accident;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Map;

@RestController @RequestMapping("/api/accidents") @RequiredArgsConstructor
public class AccidentImageController {
    private final AccidentImageService imageService;

    @PostMapping("/{id}/images")
    @PreAuthorize("hasAnyRole('CITIZEN','CONTROL_CENTRE','TRAFFIC_POLICE','SUPER_ADMIN')")
    public ResponseEntity<Map<String,Object>> upload(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        AccidentImage img = imageService.save(id, file);
        return ResponseEntity.ok(Map.of("id", img.getId(), "fileName", img.getFileName(), "contentType", img.getContentType()));
    }
}
