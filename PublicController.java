package com.roadresq.common;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
public class PublicController {
    @GetMapping("/api/public/health")
    public Map<String,Object> health(){ return Map.of("status","ok","service","RoadResQ Backend"); }
}
