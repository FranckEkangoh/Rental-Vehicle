package com.muniatech.rentalvehicle.dto;


import com.muniatech.rentalvehicle.enums.VehicleStatus;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record VehicleRequest(

    @NotBlank(message = "La marque est obligatoire")
    String brand,

    @NotBlank(message = "Le modèle est obligatoire")
    String model,

    @NotBlank(message = "Le numéro d'immatriculation est obligatoire")
    @Pattern(regexp = "^[A-Z]{2}-\\d{3}-[A-Z]{2}$",
        message = "Format attendu : AB-123-CD")
    String registrationNumber,

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être positif")
    BigDecimal price,

    @NotNull(message = "Le statut est obligatoire")
    VehicleStatus status
) {}