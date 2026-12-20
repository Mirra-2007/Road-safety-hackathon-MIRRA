package com.roadresq.user;
import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class AdminUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserSummary> list(){ return userRepository.findAll().stream().map(UserSummary::from).toList(); }

    @Transactional
    public UserSummary create(AdminCreateUserRequest req){
        if (userRepository.existsByEmail(req.email().toLowerCase())) throw new ApiException(HttpStatus.CONFLICT, "Email already registered");
        Role role = roleRepository.findByName(req.role()).orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST,"Role not configured"));
        User u = User.builder().fullName(req.fullName().trim()).email(req.email().toLowerCase().trim())
                .passwordHash(passwordEncoder.encode(req.password())).phone(req.phone()).role(role).active(req.active()==null||req.active()).build();
        return UserSummary.from(userRepository.save(u));
    }

    @Transactional
    public UserSummary setActive(Long id, boolean active){
        User u = userRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"User not found"));
        u.setActive(active); return UserSummary.from(userRepository.save(u));
    }
}
