package com.roadresq.ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AmbulancePersonnelRepository extends JpaRepository<AmbulancePersonnel, Long> {
    Optional<AmbulancePersonnel> findByUserEmail(String email);
}
