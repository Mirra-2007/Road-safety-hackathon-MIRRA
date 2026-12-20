package com.roadresq.traffic;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/traffic/updates") @RequiredArgsConstructor
public class TrafficController {
    private final TrafficService service;
    @GetMapping @PreAuthorize("hasAnyRole('TRAFFIC_POLICE','CONTROL_CENTRE','SUPER_ADMIN')")
    public ResponseEntity<List<TrafficUpdateResponse>> list(){ return ResponseEntity.ok(service.list()); }
    @PostMapping @PreAuthorize("hasRole('TRAFFIC_POLICE')")
    public ResponseEntity<TrafficUpdateResponse> create(@Valid @RequestBody TrafficUpdateRequest req, Authentication auth){ return ResponseEntity.ok(service.create(req, auth)); }
    @PatchMapping("/{id}/clearance") @PreAuthorize("hasRole('TRAFFIC_POLICE')")
    public ResponseEntity<TrafficUpdateResponse> clear(@PathVariable Long id, @RequestBody(required=false) Map<String,String> body, Authentication auth){
        String note = body == null ? null : body.get("note");
        return ResponseEntity.ok(service.clear(id, note, auth));
    }
}
