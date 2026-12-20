package com.roadresq.notification;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="emergency_notifications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(length=40) private String targetRole;
    private Long targetUserId;
    @Column(nullable=false, length=160) private String title;
    @Column(nullable=false, length=1000) private String message;
    @Column(length=40) private String type;
    @Builder.Default @Column(nullable=false) private boolean readFlag = false;
    @Column(nullable=false) private Instant createdAt;
    @PrePersist void c(){ createdAt = Instant.now(); }
}
