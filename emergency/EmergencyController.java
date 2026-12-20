package com.roadresq.emergency;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/emergencies") @RequiredArgsConstructor
public class EmergencyController {
    private final EmergencyService service;
    @PostMapping("/{accidentId}/assign") @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<AssignmentResponse> assign(@PathVariable Long accidentId, @RequestBody AssignmentRequest req, Authentication auth){ return ResponseEntity.ok(service.assign(accidentId, req, auth)); }
    @PatchMapping("/{accidentId}/status") @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','AMBULANCE_PERSONNEL','TRAFFIC_POLICE')")
    public ResponseEntity<AssignmentResponse> status(@PathVariable Long accidentId, @RequestBody StatusUpdateRequest req, Authentication auth){ return ResponseEntity.ok(service.updateStatus(accidentId, req, auth)); }
    @GetMapping @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','AMBULANCE_PERSONNEL','HOSPITAL_ADMIN','TRAFFIC_POLICE')")
    public ResponseEntity<List<AssignmentResponse>> list(){ return ResponseEntity.ok(service.list()); }
    @GetMapping("/{accidentId}/history") @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','AMBULANCE_PERSONNEL','HOSPITAL_ADMIN','TRAFFIC_POLICE')")
    public ResponseEntity<?> history(@PathVariable Long accidentId){ return ResponseEntity.ok(service.history(accidentId)); }
}
