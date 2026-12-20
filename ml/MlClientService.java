package com.roadresq.ml;
import com.roadresq.accident.*;
import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Map;

@Service @RequiredArgsConstructor
public class MlClientService {
    private final AccidentService accidentService;
    private final RestClient restClient = RestClient.create();
    @Value("${app.ml.base-url}") private String baseUrl;
    @Value("${app.ml.predict-path}") private String predictPath;

    public Map<String,Object> predictForAccident(Long accidentId, Map<String,Object> features) {
        AccidentResponse acc = accidentService.get(accidentId);
        // merge known accident facts (non-leaking) with provided features
        features.putIfAbsent("city", "Bhubaneswar");
        features.putIfAbsent("state", "Odisha");
        features.putIfAbsent("number_of_vehicles", acc.vehiclesInvolved());
        // IMPORTANT: do not send confirmed injuries/casualties as training-like outcomes; they may leak. Omitted.
        Map<?,?> ml;
        try {
            ml = restClient.post().uri(baseUrl + predictPath)
                    .contentType(MediaType.APPLICATION_JSON).body(features).retrieve().body(Map.class);
        } catch (Exception e) {
            throw new ApiException(HttpStatus.BAD_GATEWAY, "ML service unavailable: " + e.getMessage());
        }
        if (ml != null && "ok".equals(String.valueOf(ml.get("status")))) {
            String sev = String.valueOf(ml.get("predicted_severity")).toUpperCase();
            SeverityLevel level = switch (sev) {
                case "MINOR","SLIGHT" -> SeverityLevel.MINOR;
                case "MODERATE","SERIOUS","SEVERE" -> SeverityLevel.MODERATE;
                case "CRITICAL","FATAL" -> SeverityLevel.CRITICAL;
                default -> SeverityLevel.UNKNOWN;
            };
            Integer score = ml.get("severity_score") instanceof Number n ? n.intValue() : null;
            String amb = ml.get("recommended_ambulance_type") == null ? null : String.valueOf(ml.get("recommended_ambulance_type"));
            accidentService.applyPrediction(accidentId, level, score, amb);
        }
        return (Map<String,Object>) ml;
    }
}
