package com.roadresq.hospital;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/hospitals") @RequiredArgsConstructor
public class HospitalController {
    private final HospitalService service;
    @GetMapping @PreAuthorize("hasAnyRole('HOSPITAL_ADMIN','CONTROL_CENTRE','SUPER_ADMIN','AMBULANCE_PERSONNEL','TRAFFIC_POLICE')")
    public ResponseEntity<List<HospitalResponse>> list(){ return ResponseEntity.ok(service.list()); }
    @PostMapping @PreAuthorize("hasAnyRole('HOSPITAL_ADMIN','CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<HospitalResponse> create(@Valid @RequestBody HospitalRequest req){ return ResponseEntity.ok(service.create(req)); }
    @PutMapping("/{id}") @PreAuthorize("hasAnyRole('HOSPITAL_ADMIN','CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<HospitalResponse> update(@PathVariable Long id, @Valid @RequestBody HospitalRequest req){ return ResponseEntity.ok(service.update(id, req)); }
}
