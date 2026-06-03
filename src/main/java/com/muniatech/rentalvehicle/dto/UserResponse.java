package com.muniatech.rentalvehicle.dto;


import java.time.LocalDateTime;

public record UserResponse(
    Long id,
    String firstname,
    String lastname,
    String email,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
