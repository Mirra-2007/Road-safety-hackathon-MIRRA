package com.roadresq.hospital;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="hospitals")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Hospital {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=160) private String name;
    @Column(length=255) private String address;
    @Column(nullable=false) private Double latitude;
    @Column(nullable=false) private Double longitude;
    @Column(length=40) private String contactPhone;
    @Column(length=500) private String facilities; // comma-separated/simple text for demo
    @Column(length=60) private String emergencyReadiness; // e.g. AVAILABLE/ON_DIVERT/UNKNOWN (admin-reported)
    private Integer totalBeds; // admin-reported, nullable
    private Integer availableBeds; // admin-reported, nullable
    @Builder.Default @Column(nullable=false) private boolean active = true;
}

