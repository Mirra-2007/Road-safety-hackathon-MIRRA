package com.roadresq.auth;
import com.roadresq.user.RoleName;
import jakarta.validation.constraints.*;
public record RegisterRequest(
        @NotBlank @Size(max=120) String fullName,
        @NotBlank @Email @Size(max=160) String email,
        @NotBlank @Size(min=8, max=100) String password,
        @Size(max=30) String phone,
        RoleName role
) {}
