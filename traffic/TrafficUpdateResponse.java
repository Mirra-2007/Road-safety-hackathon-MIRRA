package com.roadresq.traffic;
import java.time.Instant;
public record TrafficUpdateResponse(Long id, Long accidentId, String location, String description, String disruptionType, String severity, boolean cleared, String clearanceNote, String reportedBy, Instant createdAt, Instant clearedAt) {
    static TrafficUpdateResponse from(TrafficUpdate u){
        return new TrafficUpdateResponse(u.getId(), u.getAccident()==null?null:u.getAccident().getId(), u.getLocation(), u.getDescription(), u.getDisruptionType(), u.getSeverity(), u.isCleared(), u.getClearanceNote(), u.getReportedBy(), u.getCreatedAt(), u.getClearedAt());
    }
}
