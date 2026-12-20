package com.roadresq.ambulance;
public record AmbulanceResponse(Long id,String vehicleNumber,String driverName,String contactPhone,String status,Double latitude,Double longitude,String baseLocation,boolean active) {
    public static AmbulanceResponse from(Ambulance a){ return new AmbulanceResponse(a.getId(),a.getVehicleNumber(),a.getDriverName(),a.getContactPhone(),a.getStatus().name(),a.getLatitude(),a.getLongitude(),a.getBaseLocation(),a.isActive()); }
}
