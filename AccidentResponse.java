package com.roadresq.accident;

import com.roadresq.emergency.EmergencyStatus;
import java.time.Instant;
public record AccidentResponse(
        Long id, Long reporterId, String reporterName, String title, String description, String accidentType,
        String locationAddress, Double latitude, Double longitude,
        Integer vehiclesInvolved, Integer injuries, Integer casualties, String contactPhone,
        EmergencyStatus status, String severity, Integer severityScore, String recommendedAmbulanceType,
        Instant reportedAt, Instant updatedAt
) {
    public static AccidentResponse from(Accident a) {
        return new AccidentResponse(a.getId(),
                a.getReporter()!=null?a.getReporter().getId():null,
                a.getReporter()!=null?a.getReporter().getFullName():null,
                a.getTitle(), a.getDescription(), a.getAccidentType(), a.getLocationAddress(),
                a.getLatitude(), a.getLongitude(), a.getVehiclesInvolved(), a.getInjuries(), a.getCasualties(),
                a.getContactPhone(), a.getStatus(), a.getSeverity().name(), a.getSeverityScore(),
                a.getRecommendedAmbulanceType(), a.getReportedAt(), a.getUpdatedAt());
    }
}
