package com.roadresq.traffic;
import com.roadresq.accident.Accident;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="traffic_updates")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TrafficUpdate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="accident_id")
    private Accident accident;
    @Column(length=255) private String location;
    @Column(length=1000) private String description;
    @Column(length=80) private String disruptionType;
    @Column(length=30) private String severity;
    @Builder.Default @Column(nullable=false) private boolean cleared = false;
    @Column(length=500) private String clearanceNote;
    @Column(length=120) private String reportedBy;
    @Column(nullable=false) private Instant createdAt;
    private Instant clearedAt;
    @PrePersist void c(){ createdAt = Instant.now(); }
}
