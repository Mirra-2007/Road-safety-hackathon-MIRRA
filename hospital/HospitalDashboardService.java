package com.roadresq.hospital;
import com.roadresq.accident.AccidentRepository;
import com.roadresq.common.ApiException;
import com.roadresq.emergency.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service @RequiredArgsConstructor
public class HospitalDashboardService {
    private final HospitalRepository hospitalRepository;
    private final HospitalCapacityRepository capacityRepository;
    private final EmergencyAssignmentRepository assignmentRepository;
    private final AccidentRepository accidentRepository;

    public List<Map<String,Object>> incoming(){
        List<Map<String,Object>> out = new ArrayList<>();
        for (EmergencyAssignment a : assignmentRepository.findAllByOrderByCreatedAtDesc()) {
            if (a.getHospital() == null) continue;
            Map<String,Object> m = new LinkedHashMap<>();
            m.put("assignmentId", a.getId());
            m.put("accidentId", a.getAccident().getId());
            m.put("status", a.getStatus().name());
            m.put("hospitalId", a.getHospital().getId());
            m.put("hospitalName", a.getHospital().getName());
            m.put("location", a.getAccident().getLocationAddress());
            m.put("severity", a.getAccident().getSeverity().name());
            m.put("eta", null);
            out.add(m);
        }
        return out;
    }

    public List<HospitalCapacity> capacities(){ return capacityRepository.findAll(); }

    @Transactional
    public HospitalCapacity updateCapacity(Long hospitalId, CapacityUpdateRequest req){
        Hospital h = hospitalRepository.findById(hospitalId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Hospital not found"));
        HospitalCapacity c = capacityRepository.findByHospitalId(hospitalId).orElseGet(() -> HospitalCapacity.builder().hospital(h).build());
        c.setHospital(h);
        c.setTotalBeds(req.totalBeds()); c.setAvailableBeds(req.availableBeds());
        c.setErBeds(req.erBeds()); c.setIcuBeds(req.icuBeds()); c.setVentilators(req.ventilators());
        h.setTotalBeds(req.totalBeds()); h.setAvailableBeds(req.availableBeds());
        hospitalRepository.save(h);
        return capacityRepository.save(c);
    }

    @Transactional
    public Hospital updateReadiness(Long hospitalId, ReadinessUpdateRequest req){
        Hospital h = hospitalRepository.findById(hospitalId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Hospital not found"));
        h.setEmergencyReadiness(req.readiness().trim());
        hospitalRepository.save(h);
        HospitalCapacity c = capacityRepository.findByHospitalId(hospitalId).orElseGet(() -> HospitalCapacity.builder().hospital(h).build());
        c.setHospital(h); c.setReadiness(h.getEmergencyReadiness());
        c.setTotalBeds(h.getTotalBeds()); c.setAvailableBeds(h.getAvailableBeds());
        capacityRepository.save(c);
        return h;
    }

    @Transactional
    public AssignmentResponse markArrival(Long assignmentId, String status){
        EmergencyAssignment a = assignmentRepository.findById(assignmentId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Assignment not found"));
        EmergencyStatus s = EmergencyStatus.valueOf(status);
        a.setStatus(s);
        a.getAccident().setStatus(s);
        accidentRepository.save(a.getAccident());
        assignmentRepository.save(a);
        return new AssignmentResponse(a.getId(), a.getAccident().getId(), a.getAmbulance()!=null?a.getAmbulance().getId():null,
                a.getAmbulance()!=null?a.getAmbulance().getVehicleNumber():null, a.getHospital()!=null?a.getHospital().getId():null,
                a.getHospital()!=null?a.getHospital().getName():null, a.getStatus().name(), a.getNotes(), a.getCreatedAt(), a.getUpdatedAt());
    }
}
