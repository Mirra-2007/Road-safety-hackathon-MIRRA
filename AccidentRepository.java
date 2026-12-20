package com.roadresq.accident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AccidentRepository extends JpaRepository<Accident, Long> {
    List<Accident> findAllByOrderByReportedAtDesc();
    List<Accident> findByReporterIdOrderByReportedAtDesc(Long reporterId);
    long countByStatus(com.roadresq.emergency.EmergencyStatus status);
}
