package com.roadresq.traffic;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TrafficUpdateRepository extends JpaRepository<TrafficUpdate, Long> {
    List<TrafficUpdate> findAllByOrderByCreatedAtDesc();
}
