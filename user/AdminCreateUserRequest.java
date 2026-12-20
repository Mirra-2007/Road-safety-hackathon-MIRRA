package com.roadresq.user;
import jakarta.validation.constraints.*;
public record AdminCreateUserRequest(
        @NotBlank @Size(max=120) String fullName,
        @NotBlank @Email @Size(max=160) String email,
        @NotBlank @Size(min=8, max=100) String password,
        @Size(max=30) String phone,
        @NotNull RoleName role,
        Boolean active
) {}
