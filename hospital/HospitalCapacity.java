package com.roadresq.hospital;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="hospital_capacity")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class HospitalCapacity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name="hospital_id", nullable=false, unique=true)
    private Hospital hospital;
    private Integer totalBeds;
    private Integer availableBeds;
    private Integer erBeds;
    private Integer icuBeds;
    private Integer ventilators;
    @Column(length=60) private String readiness;
    @Column(nullable=false) private Instant updatedAt;
    @PrePersist @PreUpdate void t(){ updatedAt = Instant.now(); }
}
