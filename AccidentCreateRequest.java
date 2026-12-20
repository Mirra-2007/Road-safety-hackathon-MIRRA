package com.roadresq.accident;

import com.roadresq.emergency.EmergencyStatus;
import jakarta.validation.constraints.*;
public record AccidentCreateRequest(
        @NotBlank @Size(max=160) String title,
        @Size(max=2000) String description,
        @Size(max=80) String accidentType,
        @Size(max=255) String locationAddress,
        @NotNull @DecimalMin(value="-90") @DecimalMax(value="90") Double latitude,
        @NotNull @DecimalMin(value="-180") @DecimalMax(value="180") Double longitude,
        @Min(0) @Max(100) Integer vehiclesInvolved,
        @Min(0) @Max(1000) Integer injuries,
        @Min(0) @Max(1000) Integer casualties,
        @Size(max=120) String contactPhone
) {}
