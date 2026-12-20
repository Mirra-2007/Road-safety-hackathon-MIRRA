package com.roadresq.hospital;
import jakarta.validation.constraints.NotBlank;
public record ReadinessUpdateRequest(@NotBlank String readiness) {}
