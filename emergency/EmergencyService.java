package com.roadresq.emergency;

import com.roadresq.accident.*;
import com.roadresq.ambulance.*;
import com.roadresq.common.*;
import com.roadresq.hospital.*;
import com.roadresq.notification.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor
public class EmergencyService {
    private final EmergencyAssignmentRepository assignmentRepo;
    private final EmergencyStatusHistoryRepository historyRepo;
    private final AccidentRepository accidentRepo;
    private final AmbulanceRepository ambulanceRepo;
    private final HospitalRepository hospitalRepo;
    private final NotificationRepository notificationRepo;
    private final NotificationPublisher notificationPublisher;
    private final AuditService auditService;

    @Transactional
    public AssignmentResponse assign(Long accidentId, AssignmentRequest req, Authentication auth) {
        Accident accident = accidentRepo.findById(accidentId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Accident not found"));
        Ambulance ambulance = req.ambulanceId() == null ? null : ambulanceRepo.findById(req.ambulanceId()).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Ambulance not found"));
        Hospital hospital = req.hospitalId() == null ? null : hospitalRepo.findById(req.hospitalId()).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Hospital not found"));

        EmergencyAssignment asg = assignmentRepo.findByAccidentId(accidentId).orElse(EmergencyAssignment.builder().accident(accident).build());
        asg.setAmbulance(ambulance);
        asg.setHospital(hospital);
        asg.setNotes(req.notes());
        asg.setStatus(EmergencyStatus.AMBULANCE_ASSIGNED);
        assignmentRepo.save(asg);

        accident.setStatus(EmergencyStatus.AMBULANCE_ASSIGNED);
        accidentRepo.save(accident);
        if (ambulance != null) { ambulance.setStatus(AmbulanceStatus.ASSIGNED); ambulanceRepo.save(ambulance); }

        recordHistory(accident, EmergencyStatus.AMBULANCE_ASSIGNED, "Assigned ambulance/hospital. "+(req.notes()==null?"":req.notes()), auth.getName());
        publish("Emergency assigned", "Accident #"+accidentId+" assigned to ambulance "+(ambulance!=null?ambulance.getVehicleNumber():"N/A")+".", "ASSIGNMENT");
        auditService.log(auth.getName(), "ASSIGN_EMERGENCY", "Accident", accidentId, "ambulance="+req.ambulanceId()+", hospital="+req.hospitalId());
        return toResponse(asg);
    }

    @Transactional
    public AssignmentResponse updateStatus(Long accidentId, StatusUpdateRequest req, Authentication auth) {
        Accident accident = accidentRepo.findById(accidentId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Accident not found"));
        EmergencyStatus status = EmergencyStatus.valueOf(req.status());
        accident.setStatus(status);
        accidentRepo.save(accident);

        EmergencyAssignment asg = assignmentRepo.findByAccidentId(accidentId).orElse(null);
        if (asg != null) {
            asg.setStatus(status);
            if (asg.getAmbulance() != null) {
                if (status == EmergencyStatus.EN_ROUTE) asg.getAmbulance().setStatus(AmbulanceStatus.EN_ROUTE);
                else if (status == EmergencyStatus.ARRIVED) asg.getAmbulance().setStatus(AmbulanceStatus.ON_SCENE);
                else if (status == EmergencyStatus.PATIENT_TRANSFERRED) asg.getAmbulance().setStatus(AmbulanceStatus.TRANSPORTING);
                else if (status == EmergencyStatus.COMPLETED || status == EmergencyStatus.CANCELLED) asg.getAmbulance().setStatus(AmbulanceStatus.AVAILABLE);
                ambulanceRepo.save(asg.getAmbulance());
            }
            assignmentRepo.save(asg);
        }
        recordHistory(accident, status, req.note(), auth.getName());
        publish("Emergency status updated", "Accident #"+accidentId+" status: "+status+".", "STATUS");
        auditService.log(auth.getName(), "UPDATE_EMERGENCY_STATUS", "Accident", accidentId, status.name());
        return asg != null ? toResponse(asg) : new AssignmentResponse(null, accidentId, null,null,null,null,status.name(), req.note(), accident.getReportedAt(), accident.getUpdatedAt());
    }

    public List<AssignmentResponse> list(){ return assignmentRepo.findAllByOrderByCreatedAtDesc().stream().map(this::toResponse).toList(); }
    public List<EmergencyStatusHistory> history(Long accidentId){ return historyRepo.findByAccidentIdOrderByChangedAtAsc(accidentId); }

    private void recordHistory(Accident a, EmergencyStatus status, String note, String actor){
        historyRepo.save(EmergencyStatusHistory.builder().accident(a).status(status).note(note).changedBy(actor).build());
    }
    private void publish(String title, String message, String type){
        Notification n = Notification.builder().title(title).message(message).type(type).targetRole(null).readFlag(false).build();
        notificationRepo.save(n);
        notificationPublisher.publish(n);
    }
    private AssignmentResponse toResponse(EmergencyAssignment a){
        return new AssignmentResponse(a.getId(), a.getAccident().getId(),
                a.getAmbulance()!=null?a.getAmbulance().getId():null,
                a.getAmbulance()!=null?a.getAmbulance().getVehicleNumber():null,
                a.getHospital()!=null?a.getHospital().getId():null,
                a.getHospital()!=null?a.getHospital().getName():null,
                a.getStatus().name(), a.getNotes(), a.getCreatedAt(), a.getUpdatedAt());
    }
}
