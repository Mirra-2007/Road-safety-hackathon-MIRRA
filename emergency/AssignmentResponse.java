package com.roadresq.emergency;
import java.time.Instant;
public record AssignmentResponse(Long id, Long accidentId, Long ambulanceId, String ambulanceVehicle, Long hospitalId, String hospitalName, String status, String notes, Instant createdAt, Instant updatedAt) {}
