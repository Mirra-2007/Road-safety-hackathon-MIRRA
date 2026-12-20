package com.roadresq.ambulance;
import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class AmbulanceService {
    private final AmbulanceRepository repo;
    public List<AmbulanceResponse> list(){ return repo.findAll().stream().map(AmbulanceResponse::from).toList(); }
    public List<AmbulanceResponse> available(){ return repo.findByStatus(AmbulanceStatus.AVAILABLE).stream().map(AmbulanceResponse::from).toList(); }
    @Transactional
    public AmbulanceResponse create(AmbulanceRequest r){
        Ambulance a = Ambulance.builder().vehicleNumber(r.vehicleNumber().trim()).driverName(r.driverName()).contactPhone(r.contactPhone())
                .status(r.status()).latitude(r.latitude()).longitude(r.longitude()).baseLocation(r.baseLocation()).active(r.active()==null||r.active()).build();
        return AmbulanceResponse.from(repo.save(a));
    }
    @Transactional
    public AmbulanceResponse update(Long id, AmbulanceRequest r){
        Ambulance a = repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Ambulance not found"));
        a.setVehicleNumber(r.vehicleNumber().trim()); a.setDriverName(r.driverName()); a.setContactPhone(r.contactPhone());
        a.setStatus(r.status()); a.setLatitude(r.latitude()); a.setLongitude(r.longitude()); a.setBaseLocation(r.baseLocation());
        if (r.active()!=null) a.setActive(r.active());
        return AmbulanceResponse.from(repo.save(a));
    }
    @Transactional
    public AmbulanceResponse updateStatus(Long id, AmbulanceStatus status){
        Ambulance a = repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Ambulance not found"));
        a.setStatus(status); return AmbulanceResponse.from(repo.save(a));
    }
}
