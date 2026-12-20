package com.roadresq.hospital;
import jakarta.validation.constraints.*;
public record HospitalRequest(
        @NotBlank @Size(max=160) String name,
        @Size(max=255) String address,
        @NotNull Double latitude, @NotNull Double longitude,
        @Size(max=40) String contactPhone,
        @Size(max=500) String facilities,
        @Size(max=60) String emergencyReadiness,
        Integer totalBeds, Integer availableBeds, Boolean active
) {}
