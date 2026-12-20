package com.roadresq.accident;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="accident_images")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccidentImage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="accident_id", nullable=false)
    private Accident accident;
    @Column(nullable=false, length=255) private String fileName;
    @Column(nullable=false, length=255) private String contentType;
    @Column(nullable=false, length=500) private String storagePath;
}
