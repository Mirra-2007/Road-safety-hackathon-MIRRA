package com.roadresq.accident;

import com.roadresq.user.User;
import jakarta.persistence.*;
import com.roadresq.emergency.EmergencyStatus;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "accidents", indexes = {
        @Index(name="idx_acc_status", columnList="status"),
        @Index(name="idx_acc_reported_at", columnList="reportedAt"),
        @Index(name="idx_acc_severity", columnList="severity")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Accident {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="reporter_id")
    private User reporter;

    @Column(nullable=false, length=160)
    private String title;

    @Column(length=2000)
    private String description;

    @Column(length=80)
    private String accidentType;

    @Column(length=255)
    private String locationAddress;

    @Column(nullable=false)
    private Double latitude;

    @Column(nullable=false)
    private Double longitude;

    private Integer vehiclesInvolved;
    private Integer injuries;
    private Integer casualties;

    @Column(length=120)
    private String contactPhone;

    @Builder.Default @Enumerated(EnumType.STRING) @Column(nullable=false, length=30)
    private EmergencyStatus status = EmergencyStatus.REPORTED;

    @Builder.Default @Enumerated(EnumType.STRING) @Column(nullable=false, length=30)
    private SeverityLevel severity = SeverityLevel.UNKNOWN;

    private Integer severityScore; // 0-100 from ML, nullable

    @Column(length=120)
    private String recommendedAmbulanceType;

    @Column(nullable=false, updatable=false)
    private Instant reportedAt;
    @Column(nullable=false)
    private Instant updatedAt;

    @PrePersist void onCreate(){ reportedAt = Instant.now(); updatedAt = reportedAt; }
    @PreUpdate void onUpdate(){ updatedAt = Instant.now(); }
}


