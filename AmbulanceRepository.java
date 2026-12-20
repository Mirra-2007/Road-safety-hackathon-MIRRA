package com.roadresq.ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {
    List<Ambulance> findByStatus(AmbulanceStatus status);
}
