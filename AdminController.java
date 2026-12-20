package com.roadresq.common;
import com.roadresq.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/admin") @RequiredArgsConstructor
public class AdminController {
    private final AuditLogRepository auditLogRepository;
    @GetMapping("/audit-logs") @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<List<AuditLog>> auditLogs(){ return ResponseEntity.ok(auditLogRepository.findTop100ByOrderByCreatedAtDesc()); }
}
