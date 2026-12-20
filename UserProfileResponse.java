package com.roadresq.auth;
public record UserProfileResponse(Long id, String fullName, String email, String phone, String role, boolean active, String redirectUrl) {}
