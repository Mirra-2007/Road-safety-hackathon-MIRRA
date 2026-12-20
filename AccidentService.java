package com.roadresq.accident;

import com.roadresq.common.ApiException;
import com.roadresq.emergency.EmergencyStatus;
import com.roadresq.notification.*;
import com.roadresq.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccidentService {
    private final AccidentRepository accidentRepository;
    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationPublisher notificationPublisher;

    @Transactional
    public AccidentResponse create(AccidentCreateRequest req, Authentication auth) {
        User reporter = userRepository.findByEmail(auth.getName()).orElseThrow();
        Accident a = Accident.builder()
                .reporter(reporter)
                .title(req.title().trim())
                .description(req.description())
                .accidentType(req.accidentType())
                .locationAddress(req.locationAddress())
                .latitude(req.latitude())
                .longitude(req.longitude())
                .vehiclesInvolved(req.vehiclesInvolved())
                .injuries(req.injuries())
                .casualties(req.casualties())
                .contactPhone(req.contactPhone())
                .status(EmergencyStatus.REPORTED)
                .severity(SeverityLevel.UNKNOWN)
                .build();
        Accident saved = accidentRepository.save(a);
        Notification n = Notification.builder().title("New accident reported").message("Accident #"+saved.getId()+" reported at "+saved.getLocationAddress()+".").type("ACCIDENT_REPORTED").targetRole(null).readFlag(false).build();
        notificationRepository.save(n);
        notificationPublisher.publish(n);
        return AccidentResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<AccidentResponse> listAll() {
        return accidentRepository.findAllByOrderByReportedAtDesc().stream().map(AccidentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<AccidentResponse> myReports(Authentication auth) {
        User me = userRepository.findByEmail(auth.getName()).orElseThrow();
        return accidentRepository.findByReporterIdOrderByReportedAtDesc(me.getId()).stream().map(AccidentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AccidentResponse get(Long id) {
        return AccidentResponse.from(accidentRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Accident not found")));
    }

    @Transactional
    public AccidentResponse updateStatus(Long id, EmergencyStatus status) {
        Accident a = accidentRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Accident not found"));
        a.setStatus(status);
        return AccidentResponse.from(accidentRepository.save(a));
    }

    @Transactional
    public void applyPrediction(Long id, SeverityLevel severity, Integer score, String recommendedAmbulanceType) {
        Accident a = accidentRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Accident not found"));
        a.setSeverity(severity);
        a.setSeverityScore(score);
        a.setRecommendedAmbulanceType(recommendedAmbulanceType);
        accidentRepository.save(a);
    }
}
