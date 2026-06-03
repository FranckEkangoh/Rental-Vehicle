package com.muniatech.rentalvehicle.dto;


import com.muniatech.rentalvehicle.enums.VehicleStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VehicleResponse(
    Long id,
    String brand,
    String model,
    String registrationNumber,
    BigDecimal price,
    VehicleStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}