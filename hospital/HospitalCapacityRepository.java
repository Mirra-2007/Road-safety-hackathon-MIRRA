package com.roadresq.hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface HospitalCapacityRepository extends JpaRepository<HospitalCapacity, Long> {
    Optional<HospitalCapacity> findByHospitalId(Long hospitalId);
}
