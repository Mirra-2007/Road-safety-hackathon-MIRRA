package com.roadresq.ambulance;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="ambulance_details")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Ambulance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=60) private String vehicleNumber;
    @Column(length=120) private String driverName;
    @Column(length=30) private String contactPhone;
    @Builder.Default @Enumerated(EnumType.STRING) @Column(nullable=false, length=30) private AmbulanceStatus status = AmbulanceStatus.AVAILABLE;
    private Double latitude;
    private Double longitude;
    @Column(length=120) private String baseLocation;
    @Builder.Default @Column(nullable=false) private boolean active = true;
}
