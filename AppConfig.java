package com.roadresq.common;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="app_config")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AppConfig {
    @Id @Column(name="config_key", length=120) private String key;
    @Column(name="config_value", length=2000) private String value;
}
