package com.roadresq.ml;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/ml") @RequiredArgsConstructor
public class MlController {
    private final MlClientService mlClientService;
    @PostMapping("/predict/{accidentId}")
    @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','TRAFFIC_POLICE')")
    public ResponseEntity<Map<String,Object>> predict(@PathVariable Long accidentId, @RequestBody(required = false) Map<String,Object> features){
        return ResponseEntity.ok(mlClientService.predictForAccident(accidentId, features == null ? new java.util.HashMap<>() : new java.util.HashMap<>(features)));
    }
}
