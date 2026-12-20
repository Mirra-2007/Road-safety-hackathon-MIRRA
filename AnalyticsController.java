package com.roadresq.common;
import com.roadresq.accident.AccidentRepository;
import com.roadresq.ambulance.AmbulanceRepository;
import com.roadresq.emergency.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/analytics") @RequiredArgsConstructor
public class AnalyticsController {
    private final AccidentRepository accidentRepository;
    private final EmergencyAssignmentRepository assignmentRepository;
    private final AmbulanceRepository ambulanceRepository;

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('CONTROL_CENTRE','SUPER_ADMIN','TRAFFIC_POLICE','HOSPITAL_ADMIN')")
    public ResponseEntity<Map<String,Object>> summary() {
        Map<String,Object> m = new LinkedHashMap<>();
        m.put("totalAccidents", accidentRepository.count());
        m.put("activeEmergencies", accidentRepository.findAll().stream().filter(a -> a.getStatus()!=EmergencyStatus.COMPLETED && a.getStatus()!=EmergencyStatus.CANCELLED).count());
        m.put("completedEmergencies", accidentRepository.countByStatus(EmergencyStatus.COMPLETED));
        m.put("availableAmbulances", ambulanceRepository.findByStatus(com.roadresq.ambulance.AmbulanceStatus.AVAILABLE).size());
        Map<String, Long> bySeverity = new LinkedHashMap<>();
        accidentRepository.findAll().forEach(a -> bySeverity.merge(a.getSeverity().name(), 1L, Long::sum));
        m.put("severityDistribution", bySeverity);
        Map<String, Long> byStatus = new LinkedHashMap<>();
        accidentRepository.findAll().forEach(a -> byStatus.merge(a.getStatus().name(), 1L, Long::sum));
        m.put("statusDistribution", byStatus);
        return ResponseEntity.ok(m);
    }
}
