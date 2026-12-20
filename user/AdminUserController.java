package com.roadresq.user;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List; import java.util.Map;
@RestController @RequestMapping("/api/admin/users") @RequiredArgsConstructor
public class AdminUserController {
    private final AdminUserService service;
    @GetMapping @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<List<UserSummary>> list(){ return ResponseEntity.ok(service.list()); }
    @PostMapping @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<UserSummary> create(@Valid @RequestBody AdminCreateUserRequest req){ return ResponseEntity.ok(service.create(req)); }
    @PatchMapping("/{id}/active") @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<UserSummary> setActive(@PathVariable Long id, @RequestBody Map<String,Boolean> body){
        return ResponseEntity.ok(service.setActive(id, Boolean.TRUE.equals(body.get("active"))));
    }
}
