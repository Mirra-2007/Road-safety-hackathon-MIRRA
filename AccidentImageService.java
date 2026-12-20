package com.roadresq.accident;

import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service @RequiredArgsConstructor
public class AccidentImageService {
    private final AccidentRepository accidentRepository;
    private final AccidentImageRepository imageRepository;
    @Value("${app.upload-dir:./uploads}") private String uploadDir;

    public AccidentImage save(Long accidentId, MultipartFile file) throws IOException {
        Accident acc = accidentRepository.findById(accidentId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Accident not found"));
        String ct = Optional.ofNullable(file.getContentType()).orElse("");
        if (!ct.startsWith("image/")) throw new ApiException(HttpStatus.BAD_REQUEST, "Only image uploads are allowed");
        if (file.getSize() > 5L*1024*1024) throw new ApiException(HttpStatus.BAD_REQUEST, "File too large (max 5MB)");
        Path dir = Paths.get(uploadDir, "accidents", String.valueOf(accidentId)).toAbsolutePath().normalize();
        Files.createDirectories(dir);
        String safeName = UUID.randomUUID() + "-" + Objects.requireNonNullElse(file.getOriginalFilename(),"image").replaceAll("[^a-zA-Z0-9._-]","_");
        Path target = dir.resolve(safeName);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        AccidentImage img = AccidentImage.builder().accident(acc).fileName(safeName).contentType(ct).storagePath(target.toString()).build();
        return imageRepository.save(img);
    }
    public List<AccidentImage> list(Long accidentId){ return imageRepository.findByAccidentId(accidentId); }
}
