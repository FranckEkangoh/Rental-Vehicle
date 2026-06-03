package com.muniatech.rentalvehicle.mapper;


import com.muniatech.rentalvehicle.dto.VehicleRequest;
import com.muniatech.rentalvehicle.dto.VehicleResponse;
import com.muniatech.rentalvehicle.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehicleMapper {

  public Vehicle toEntity(VehicleRequest request) {
    return Vehicle.builder()
        .brand(request.brand())
        .model(request.model())
        .registrationNumber(request.registrationNumber())
        .price(request.price())
        .status(request.status())
        .build();
  }

  public VehicleResponse toResponse(Vehicle vehicle) {
    return new VehicleResponse(
        vehicle.getId(),
        vehicle.getBrand(),
        vehicle.getModel(),
        vehicle.getRegistrationNumber(),
        vehicle.getPrice(),
        vehicle.getStatus(),
        vehicle.getCreatedAt(),
        vehicle.getUpdatedAt()
    );
  }

  public void updateEntityFromRequest(VehicleRequest request, Vehicle vehicle) {
    vehicle.setBrand(request.brand());
    vehicle.setModel(request.model());
    vehicle.setRegistrationNumber(request.registrationNumber());
    vehicle.setPrice(request.price());
    vehicle.setStatus(request.status());
  }
}