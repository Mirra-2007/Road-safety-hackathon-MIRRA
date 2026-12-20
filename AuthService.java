package com.roadresq.auth;

import com.roadresq.common.ApiException;
import com.roadresq.security.JwtService;
import com.roadresq.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email().toLowerCase())) {
            throw new ApiException(HttpStatus.CONFLICT, "Email is already registered");
        }
        RoleName roleName = req.role() == null ? RoleName.CITIZEN : req.role();
        if (roleName != RoleName.CITIZEN) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only citizen self-registration is allowed. Other roles require administrator provisioning.");
        }
        Role role = roleRepository.findByName(roleName).orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Role not configured"));
        User user = User.builder()
                .fullName(req.fullName().trim())
                .email(req.email().toLowerCase().trim())
                .passwordHash(passwordEncoder.encode(req.password()))
                .phone(req.phone())
                .role(role)
                .active(true)
                .build();
        userRepository.save(user);
        return login(new LoginRequest(req.email(), req.password()));
    }

    public AuthResponse login(LoginRequest req) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email().toLowerCase().trim(), req.password()));
        UserDetails principal = (UserDetails) auth.getPrincipal();
        User user = userRepository.findByEmail(principal.getUsername()).orElseThrow();
        String token = jwtService.generateToken(principal, user.getRole().getName().name(), user.getId(), user.getFullName());
        return new AuthResponse(token, user.getId(), user.getFullName(), user.getEmail(), user.getRole().getName().name(), redirectFor(user.getRole().getName().name()));
    }

    public UserProfileResponse me(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
        String role = user.getRole().getName().name();
        return new UserProfileResponse(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), role, user.isActive(), redirectFor(role));
    }

    public static String redirectFor(String role) {
        return switch (role) {
            case "AMBULANCE_PERSONNEL" -> "/frontend/ambulance-dashboard.html";
            case "HOSPITAL_ADMIN" -> "/frontend/hospital-dashboard.html";
            case "TRAFFIC_POLICE" -> "/frontend/traffic-dashboard.html";
            case "CONTROL_CENTRE", "CONTROL_CENTRE_OPERATOR" -> "/frontend/control-centre-dashboard.html";
            case "SUPER_ADMIN" -> "/frontend/admin-dashboard.html";
            default -> "/frontend/citizen-dashboard.html";
        };
    }
}
