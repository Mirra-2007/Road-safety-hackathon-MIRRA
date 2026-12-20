package com.roadresq.config;

import com.roadresq.security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;
import java.util.Arrays;
import java.util.List;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    private final UserDetailsService userDetailsService;

    @Value("${app.cors.allowed-origins}")
    private String allowedOrigins;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/ws/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/public/**", "/actuator/health").permitAll()
                .requestMatchers("/api/admin/**").hasRole("SUPER_ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/accidents/**").hasAnyRole("CITIZEN","CONTROL_CENTRE","TRAFFIC_POLICE","SUPER_ADMIN")
                .requestMatchers("/api/ambulances/**", "/api/ambulance/**").hasAnyRole("AMBULANCE_PERSONNEL","CONTROL_CENTRE","SUPER_ADMIN")
                .requestMatchers("/api/hospitals/**", "/api/hospital/**").hasAnyRole("HOSPITAL_ADMIN","CONTROL_CENTRE","SUPER_ADMIN","AMBULANCE_PERSONNEL")
                .requestMatchers("/api/traffic/**").hasAnyRole("TRAFFIC_POLICE","CONTROL_CENTRE","SUPER_ADMIN")
                .requestMatchers("/api/dashboards/citizen").hasRole("CITIZEN")
                .requestMatchers("/api/dashboards/ambulance").hasRole("AMBULANCE_PERSONNEL")
                .requestMatchers("/api/dashboards/hospital").hasRole("HOSPITAL_ADMIN")
                .requestMatchers("/api/dashboards/traffic").hasRole("TRAFFIC_POLICE")
                .requestMatchers("/api/dashboards/control").hasRole("CONTROL_CENTRE")
                .requestMatchers("/api/dashboards/admin").hasRole("SUPER_ADMIN")
                .requestMatchers("/api/emergencies/**").hasAnyRole("CONTROL_CENTRE","AMBULANCE_PERSONNEL","HOSPITAL_ADMIN","TRAFFIC_POLICE","SUPER_ADMIN")
                .requestMatchers("/api/ml/**").hasAnyRole("CONTROL_CENTRE","SUPER_ADMIN","TRAFFIC_POLICE")
                .requestMatchers("/api/analytics/**").hasAnyRole("CONTROL_CENTRE","SUPER_ADMIN","TRAFFIC_POLICE","HOSPITAL_ADMIN")
                .anyRequest().authenticated()
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
    @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception { return config.getAuthenticationManager(); }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();
        cfg.setAllowedOrigins(Arrays.stream(allowedOrigins.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toList());
        cfg.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));
        cfg.setAllowedHeaders(List.of("Authorization","Content-Type","Accept"));
        cfg.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cfg);
        return source;
    }
}
