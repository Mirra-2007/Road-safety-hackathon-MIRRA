package com.roadresq.emergency;
import com.roadresq.accident.Accident;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="incident_status_history")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmergencyStatusHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="accident_id", nullable=false)
    private Accident accident;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=30) private EmergencyStatus status;
    @Column(length=500) private String note;
    @Column(length=120) private String changedBy;
    @Column(nullable=false) private Instant changedAt;
    @PrePersist void c(){ changedAt = Instant.now(); }
}
