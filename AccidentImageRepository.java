package com.roadresq.accident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AccidentImageRepository extends JpaRepository<AccidentImage, Long> {
    List<AccidentImage> findByAccidentId(Long accidentId);
}
