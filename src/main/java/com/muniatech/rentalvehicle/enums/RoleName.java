package com.muniatech.rentalvehicle.enums;

public enum RoleName {

  // — Administration —
  ROLE_SUPER_ADMIN,       // Accès total, gestion technique
  ROLE_ADMIN,             // Gestion opérationnelle globale

  // — Commercial & Ventes —
  ROLE_SALES_MANAGER,     // Responsable commercial
  ROLE_SALES_AGENT,       // Agent de vente véhicules

  // — Location —
  ROLE_RENTAL_MANAGER,    // Responsable location
  ROLE_RENTAL_AGENT,      // Agent de location

  // — Technique —
  ROLE_MECHANIC,          // Technicien / Garage
  ROLE_FLEET_MANAGER,     // Gestionnaire de flotte

  // — Finance —
  ROLE_ACCOUNTANT,        // Comptable

  // — Clients —
  ROLE_CUSTOMER           // Client (portail self-service)
}
