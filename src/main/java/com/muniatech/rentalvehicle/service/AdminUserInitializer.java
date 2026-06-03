package com.muniatech.rentalvehicle.service;

import com.muniatech.rentalvehicle.entity.Role;
import com.muniatech.rentalvehicle.entity.User;
import com.muniatech.rentalvehicle.enums.RoleName;
import com.muniatech.rentalvehicle.exception.ResourceNotFoundException;
import com.muniatech.rentalvehicle.repository.RoleRepository;
import com.muniatech.rentalvehicle.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminUserInitializer {

  private final RoleRepository roleRepository;

  @Bean
  public CommandLineRunner createAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    return args -> {
      if (userRepository.findByEmail("admin@muniatech.com").isEmpty()) {
        User user = User.builder()
            .firstname("admin")
            .lastname("admin")
            .email("admin@muniatech.com")
            .password(passwordEncoder.encode("admin1234"))
            .build();

        Role role = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Role Not Found"));
        user.getRoles().add(role);
        userRepository.save(user);
        log.info("Admin User created");
      }

      if (userRepository.findByEmail("super.admin@muniatech.com").isEmpty()) {
        User user = User.builder()
            .firstname("superadmin")
            .lastname("superadmin")
            .email("super.admin@muniatech.com")
            .password(passwordEncoder.encode("superadmin1234"))
            .build();
        Role role = roleRepository.findByName(RoleName.ROLE_SUPER_ADMIN)
            .orElseThrow(() -> new ResourceNotFoundException("Role Not Found"));
        user.getRoles().add(role);
        userRepository.save(user);
        log.info("Super admin User created");
      }
    };
  }
}
