package com.roadresq.notification;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/notifications") @RequiredArgsConstructor
public class NotificationController {
    private final NotificationRepository repo;
    @GetMapping
    public ResponseEntity<List<Notification>> list(){
        return ResponseEntity.ok(repo.findTop50ByTargetRoleOrTargetRoleIsNullOrderByCreatedAtDesc(null));
    }
}
