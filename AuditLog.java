package com.roadresq.common;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="audit_logs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuditLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(length=120) private String actorEmail;
    @Column(length=60) private String action;
    @Column(length=120) private String entityType;
    private Long entityId;
    @Column(length=1000) private String details;
    @Column(nullable=false) private Instant createdAt;
    @PrePersist void c(){ createdAt = Instant.now(); }
}
