package com.roadresq.traffic;
import com.roadresq.accident.Accident;
import com.roadresq.accident.AccidentRepository;
import com.roadresq.common.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;

@Service @RequiredArgsConstructor
public class TrafficService {
    private final TrafficUpdateRepository repo;
    private final AccidentRepository accidentRepository;

    public List<TrafficUpdateResponse> list(){ return repo.findAllByOrderByCreatedAtDesc().stream().map(TrafficUpdateResponse::from).toList(); }

    @Transactional
    public TrafficUpdateResponse create(TrafficUpdateRequest req, Authentication auth){
        Accident a = accidentRepository.findById(req.accidentId()).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Accident not found"));
        TrafficUpdate u = TrafficUpdate.builder().accident(a).location(req.location().trim()).description(req.description().trim())
                .disruptionType(req.disruptionType().trim()).severity(req.severity().trim()).reportedBy(auth.getName()).cleared(false).build();
        return TrafficUpdateResponse.from(repo.save(u));
    }

    @Transactional
    public TrafficUpdateResponse clear(Long id, String note, Authentication auth){
        TrafficUpdate u = repo.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Traffic update not found"));
        u.setCleared(true);
        u.setClearanceNote(note);
        u.setClearedAt(Instant.now());
        if (u.getReportedBy() == null) u.setReportedBy(auth.getName());
        return TrafficUpdateResponse.from(repo.save(u));
    }
}
