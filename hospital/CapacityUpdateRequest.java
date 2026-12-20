package com.roadresq.hospital;
import jakarta.validation.constraints.*;
public record CapacityUpdateRequest(@NotNull @Min(0) Integer totalBeds, @NotNull @Min(0) Integer availableBeds, @Min(0) Integer erBeds, @Min(0) Integer icuBeds, @Min(0) Integer ventilators) {}
