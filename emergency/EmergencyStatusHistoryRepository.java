package com.roadresq.emergency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EmergencyStatusHistoryRepository extends JpaRepository<EmergencyStatusHistory, Long> {
    List<EmergencyStatusHistory> findByAccidentIdOrderByChangedAtAsc(Long accidentId);
}
