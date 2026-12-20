package com.roadresq.hospital;
import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class HospitalService {
    private final HospitalRepository repo;
    public List<HospitalResponse> list(){ return repo.findAll().stream().map(HospitalResponse::from).toList(); }
    @Transactional public HospitalResponse create(HospitalRequest r){
        Hospital h = Hospital.builder().name(r.name().trim()).address(r.address()).latitude(r.latitude()).longitude(r.longitude())
                .contactPhone(r.contactPhone()).facilities(r.facilities()).emergencyReadiness(r.emergencyReadiness())
                .totalBeds(r.totalBeds()).availableBeds(r.availableBeds()).active(r.active()==null||r.active()).build();
        return HospitalResponse.from(repo.save(h));
    }
    @Transactional public HospitalResponse update(Long id, HospitalRequest r){
        Hospital h = repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Hospital not found"));
        h.setName(r.name().trim()); h.setAddress(r.address()); h.setLatitude(r.latitude()); h.setLongitude(r.longitude());
        h.setContactPhone(r.contactPhone()); h.setFacilities(r.facilities()); h.setEmergencyReadiness(r.emergencyReadiness());
        h.setTotalBeds(r.totalBeds()); h.setAvailableBeds(r.availableBeds()); if(r.active()!=null) h.setActive(r.active());
        return HospitalResponse.from(repo.save(h));
    }
}
