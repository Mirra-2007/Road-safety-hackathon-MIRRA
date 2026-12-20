package com.roadresq.emergency;

import com.roadresq.accident.Accident;
import com.roadresq.ambulance.Ambulance;
import com.roadresq.hospital.Hospital;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="ambulance_assignments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmergencyAssignment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="accident_id", nullable=false, unique=true)
    private Accident accident;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ambulance_id")
    private Ambulance ambulance;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="hospital_id")
    private Hospital hospital;
    @Builder.Default @Enumerated(EnumType.STRING) @Column(nullable=false, length=30)
    private EmergencyStatus status = EmergencyStatus.REPORTED;
    @Column(length=500) private String notes;
    @Column(nullable=false) private Instant createdAt;
    @Column(nullable=false) private Instant updatedAt;
    @PrePersist void c(){ createdAt=Instant.now(); updatedAt=createdAt; }
    @PreUpdate void u(){ updatedAt=Instant.now(); }
}
