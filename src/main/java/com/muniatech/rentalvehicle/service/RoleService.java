package com.muniatech.rentalvehicle.service;

import com.muniatech.rentalvehicle.entity.Role;
import com.muniatech.rentalvehicle.enums.RoleName;
import com.muniatech.rentalvehicle.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoleService {

  private final RoleRepository roleRepository;

  // ── Lecture ───────────────────────────────────────────────────────────────

  public Role findByName(RoleName name) {
    return roleRepository.findByName(name)
        .orElseThrow(() -> new RuntimeException("Rôle introuvable : " + name));
  }

  public List<Role> findAll() {
    return roleRepository.findAll();
  }

  // ── Initialisation au démarrage ───────────────────────────────────────────

  /**
   * Insère en base tous les rôles définis dans l'enum s'ils n'existent pas encore.
   * Appelé automatiquement au démarrage de l'application.
   */
  @PostConstruct
  @Transactional
  public void initRoles() {
    Arrays.stream(RoleName.values()).forEach(roleName -> {
      if (!roleRepository.existsByName(roleName)) {
        roleRepository.save(Role.builder().name(roleName).build());
        log.info("Rôle initialisé : {}", roleName);
      }
    });
  }
}
