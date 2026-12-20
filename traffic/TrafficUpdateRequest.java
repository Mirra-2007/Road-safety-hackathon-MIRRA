package com.roadresq.traffic;
import jakarta.validation.constraints.*;
public record TrafficUpdateRequest(@NotNull Long accidentId, @NotBlank @Size(max=255) String location, @NotBlank @Size(max=1000) String description, @NotBlank @Size(max=80) String disruptionType, @NotBlank @Size(max=30) String severity) {}
