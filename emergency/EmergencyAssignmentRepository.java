package com.roadresq.emergency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
public interface EmergencyAssignmentRepository extends JpaRepository<EmergencyAssignment, Long> {
    Optional<EmergencyAssignment> findByAccidentId(Long accidentId);
    List<EmergencyAssignment> findAllByOrderByCreatedAtDesc();
}
