package com.muniatech.rentalvehicle.dto;


import jakarta.validation.constraints.*;

public record UserRequest(

    @NotBlank(message = "Le prénom est obligatoire")
    String firstname,

    @NotBlank(message = "Le nom est obligatoire")
    String lastname,

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    String email,

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
    String password
) {}
