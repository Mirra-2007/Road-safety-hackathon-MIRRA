package com.roadresq.config;

import com.roadresq.ambulance.*;
import com.roadresq.hospital.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@RequiredArgsConstructor
public class DemoDataSeeder {
    private final HospitalRepository hospitalRepository;
    private final AmbulanceRepository ambulanceRepository;

    @Bean
    CommandLineRunner seedDemoBhubaneswar() {
        return args -> {
            if (hospitalRepository.count() == 0) {
                hospitalRepository.save(Hospital.builder().name("AIIMS Bhubaneswar (demo record)").address("Sijua, Patrapada, Bhubaneswar").latitude(20.2311).longitude(85.7755).contactPhone("0674-2476789").facilities("Trauma, ICU, Emergency (demo)").emergencyReadiness("ADMIN_REPORTED").active(true).build());
                hospitalRepository.save(Hospital.builder().name("Capital Hospital (demo record)").address("Unit 6, Bhubaneswar").latitude(20.2605).longitude(85.8337).contactPhone("0674-2391983").facilities("Emergency, General (demo)").emergencyReadiness("ADMIN_REPORTED").active(true).build());
                hospitalRepository.save(Hospital.builder().name("KIMS Hospital (demo record)").address("Patia, Bhubaneswar").latitude(20.3533).longitude(85.8189).contactPhone("0674-7111000").facilities("Emergency, Trauma (demo)").emergencyReadiness("ADMIN_REPORTED").active(true).build());
            }
            if (ambulanceRepository.count() == 0) {
                ambulanceRepository.save(Ambulance.builder().vehicleNumber("OD-05-AMB-1001").driverName("Demo Driver A").contactPhone("9000000001").status(AmbulanceStatus.AVAILABLE).latitude(20.27).longitude(85.84).baseLocation("Bhubaneswar Central (simulated)").active(true).build());
                ambulanceRepository.save(Ambulance.builder().vehicleNumber("OD-05-AMB-1002").driverName("Demo Driver B").contactPhone("9000000002").status(AmbulanceStatus.AVAILABLE).latitude(20.29).longitude(85.82).baseLocation("Patia (simulated)").active(true).build());
            }
        };
    }
}
