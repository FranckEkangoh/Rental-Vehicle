package com.muniatech.rentalvehicle.repository;


import com.muniatech.rentalvehicle.entity.Vehicle;
import com.muniatech.rentalvehicle.enums.VehicleStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

  Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

  boolean existsByRegistrationNumber(String registrationNumber);

  Page<Vehicle> findByStatus(VehicleStatus status, Pageable pageable);
}
