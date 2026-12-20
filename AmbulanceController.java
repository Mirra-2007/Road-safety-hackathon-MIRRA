package com.roadresq.ambulance;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Map;
@RestController @RequestMapping("/api/ambulances") @RequiredArgsConstructor
public class AmbulanceController {
    private final AmbulanceService service;
    @GetMapping @PreAuthorize("hasAnyRole('AMBULANCE_PERSONNEL','CONTROL_CENTRE','SUPER_ADMIN','TRAFFIC_POLICE')")
    public ResponseEntity<List<AmbulanceResponse>> list(){ return ResponseEntity.ok(service.list()); }
    @GetMapping("/available") @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<List<AmbulanceResponse>> available(){ return ResponseEntity.ok(service.available()); }
    @PostMapping @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<AmbulanceResponse> create(@Valid @RequestBody AmbulanceRequest req){ return ResponseEntity.ok(service.create(req)); }
    @PutMapping("/{id}") @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<AmbulanceResponse> update(@PathVariable Long id, @Valid @RequestBody AmbulanceRequest req){ return ResponseEntity.ok(service.update(id, req)); }
    @PatchMapping("/{id}/status") @PreAuthorize("hasAnyRole('AMBULANCE_PERSONNEL','CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<AmbulanceResponse> status(@PathVariable Long id, @RequestBody Map<String,String> body){
        return ResponseEntity.ok(service.updateStatus(id, AmbulanceStatus.valueOf(body.get("status"))));
    }
}
