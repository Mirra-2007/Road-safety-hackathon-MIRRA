package com.roadresq.security;

import com.roadresq.user.User;
import com.roadresq.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        List<GrantedAuthority> auths = List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName().name()));
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(), user.getPasswordHash(), user.isActive(), true, true, true, auths);
    }
}
