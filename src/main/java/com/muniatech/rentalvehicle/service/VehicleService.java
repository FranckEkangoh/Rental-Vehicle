package com.muniatech.rentalvehicle.service;


import com.muniatech.rentalvehicle.dto.VehicleRequest;
import com.muniatech.rentalvehicle.dto.VehicleResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VehicleService {
  VehicleResponse create(VehicleRequest request);
  VehicleResponse update(Long id, VehicleRequest request);
  void delete(Long id);
  VehicleResponse findById(Long id);
  Page<VehicleResponse> findAll(Pageable pageable);
}
