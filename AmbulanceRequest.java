package com.roadresq.ambulance;
import jakarta.validation.constraints.*;
public record AmbulanceRequest(
        @NotBlank @Size(max=60) String vehicleNumber,
        @Size(max=120) String driverName,
        @Size(max=30) String contactPhone,
        @NotNull AmbulanceStatus status,
        Double latitude, Double longitude,
        @Size(max=120) String baseLocation,
        Boolean active
) {}
