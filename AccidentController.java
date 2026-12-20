package com.roadresq.accident;

import com.roadresq.emergency.EmergencyStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accidents")
@RequiredArgsConstructor
public class AccidentController {
    private final AccidentService accidentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CITIZEN','CONTROL_CENTRE','TRAFFIC_POLICE','SUPER_ADMIN')")
    public ResponseEntity<AccidentResponse> create(@Valid @RequestBody AccidentCreateRequest req, Authentication auth) {
        return ResponseEntity.ok(accidentService.create(req, auth));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('CONTROL_CENTRE','TRAFFIC_POLICE','SUPER_ADMIN','HOSPITAL_ADMIN','AMBULANCE_PERSONNEL')")
    public ResponseEntity<List<AccidentResponse>> listAll() { return ResponseEntity.ok(accidentService.listAll()); }

    @GetMapping("/mine")
    @PreAuthorize("hasAnyRole('CITIZEN','CONTROL_CENTRE','TRAFFIC_POLICE','SUPER_ADMIN')")
    public ResponseEntity<List<AccidentResponse>> mine(Authentication auth) { return ResponseEntity.ok(accidentService.myReports(auth)); }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CITIZEN','CONTROL_CENTRE','TRAFFIC_POLICE','SUPER_ADMIN','HOSPITAL_ADMIN','AMBULANCE_PERSONNEL')")
    public ResponseEntity<AccidentResponse> get(@PathVariable Long id) { return ResponseEntity.ok(accidentService.get(id)); }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','TRAFFIC_POLICE')")
    public ResponseEntity<AccidentResponse> updateStatus(@PathVariable Long id, @RequestBody Map<String,String> body) {
        EmergencyStatus status = EmergencyStatus.valueOf(body.get("status"));
        return ResponseEntity.ok(accidentService.updateStatus(id, status));
    }
}
