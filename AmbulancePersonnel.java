package com.roadresq.ambulance;
import com.roadresq.user.User;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="ambulance_personnel")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AmbulancePersonnel {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id", nullable=false, unique=true)
    private User user;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ambulance_id")
    private Ambulance ambulance;
}
