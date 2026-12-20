package com.roadresq.hospital;
import com.roadresq.emergency.AssignmentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/hospital") @RequiredArgsConstructor
public class HospitalOpsController {
    private final HospitalDashboardService service;
    private final HospitalRepository hospitalRepository;

    @GetMapping("/incoming") @PreAuthorize("hasRole('HOSPITAL_ADMIN')")
    public ResponseEntity<List<Map<String,Object>>> incoming(){ return ResponseEntity.ok(service.incoming()); }

    @PatchMapping("/capacity") @PreAuthorize("hasRole('HOSPITAL_ADMIN')")
    public ResponseEntity<?> capacity(@Valid @RequestBody CapacityUpdateRequest req){
        Long hospitalId = hospitalRepository.findAll().stream().findFirst().map(Hospital::getId).orElseThrow();
        return ResponseEntity.ok(service.updateCapacity(hospitalId, req));
    }

    @PatchMapping("/readiness") @PreAuthorize("hasRole('HOSPITAL_ADMIN')")
    public ResponseEntity<?> readiness(@Valid @RequestBody ReadinessUpdateRequest req){
        Long hospitalId = hospitalRepository.findAll().stream().findFirst().map(Hospital::getId).orElseThrow();
        return ResponseEntity.ok(service.updateReadiness(hospitalId, req));
    }

    @PatchMapping("/assignments/{id}/arrival") @PreAuthorize("hasRole('HOSPITAL_ADMIN')")
    public ResponseEntity<AssignmentResponse> arrival(@PathVariable Long id, @RequestBody Map<String,String> body){
        return ResponseEntity.ok(service.markArrival(id, body.getOrDefault("status","ARRIVED")));
    }
}
