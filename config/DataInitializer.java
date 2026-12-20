package com.roadresq.config;

import com.roadresq.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedRolesAndAdmin() {
        return args -> {
            for (RoleName rn : RoleName.values()) {
                roleRepository.findByName(rn).orElseGet(() -> roleRepository.save(Role.builder().name(rn).build()));
            }
            if (!userRepository.existsByEmail("admin@roadresq.in")) {
                Role adminRole = roleRepository.findByName(RoleName.SUPER_ADMIN).orElseThrow();
                userRepository.save(User.builder()
                        .fullName("RoadResQ Super Admin")
                        .email("admin@roadresq.in")
                        .passwordHash(passwordEncoder.encode("Admin@123"))
                        .phone("9999999999")
                        .role(adminRole)
                        .active(true)
                        .build());
            }
        };
    }
}
