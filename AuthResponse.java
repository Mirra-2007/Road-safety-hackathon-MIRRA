package com.roadresq.auth;
public record AuthResponse(String token, Long userId, String fullName, String email, String role, String redirectUrl) {}
