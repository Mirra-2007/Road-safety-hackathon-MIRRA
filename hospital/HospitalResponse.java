package com.roadresq.hospital;
public record HospitalResponse(Long id,String name,String address,Double latitude,Double longitude,String contactPhone,String facilities,String emergencyReadiness,Integer totalBeds,Integer availableBeds,boolean active){
    public static HospitalResponse from(Hospital h){ return new HospitalResponse(h.getId(),h.getName(),h.getAddress(),h.getLatitude(),h.getLongitude(),h.getContactPhone(),h.getFacilities(),h.getEmergencyReadiness(),h.getTotalBeds(),h.getAvailableBeds(),h.isActive()); }
}
