package com.muniatech.rentalvehicle.service;


import com.muniatech.rentalvehicle.dto.VehicleRequest;
import com.muniatech.rentalvehicle.dto.VehicleResponse;
import com.muniatech.rentalvehicle.entity.Vehicle;
import com.muniatech.rentalvehicle.exception.ResourceNotFoundException;
import com.muniatech.rentalvehicle.mapper.VehicleMapper;
import com.muniatech.rentalvehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

  private final VehicleRepository vehicleRepository;
  private final VehicleMapper vehicleMapper;

  @Override
  public VehicleResponse create(VehicleRequest request) {
    Vehicle vehicle = vehicleMapper.toEntity(request);
    Vehicle saved = vehicleRepository.save(vehicle);
    return vehicleMapper.toResponse(saved);
  }

  @Override
  public VehicleResponse update(Long id, VehicleRequest request) {
    Vehicle vehicle = findVehicleOrThrow(id);
    vehicleMapper.updateEntityFromRequest(request, vehicle);
    Vehicle updated = vehicleRepository.save(vehicle);
    return vehicleMapper.toResponse(updated);
  }

  @Override
  public void delete(Long id) {
    Vehicle vehicle = findVehicleOrThrow(id);
    vehicleRepository.delete(vehicle);
  }

  @Override
  @Transactional(readOnly = true)
  public VehicleResponse findById(Long id) {
    Vehicle vehicle = findVehicleOrThrow(id);
    return vehicleMapper.toResponse(vehicle);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<VehicleResponse> findAll(Pageable pageable) {
    return vehicleRepository.findAll(pageable)
        .map(vehicleMapper::toResponse);
  }

  private Vehicle findVehicleOrThrow(Long id) {
    return vehicleRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Véhicule non trouvé avec l'id : " + id));
  }
}