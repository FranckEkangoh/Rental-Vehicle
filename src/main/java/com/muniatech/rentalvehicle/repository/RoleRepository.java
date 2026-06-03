package com.muniatech.rentalvehicle.repository;

import com.muniatech.rentalvehicle.entity.Role;
import com.muniatech.rentalvehicle.enums.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

  Optional<Role> findByName(RoleName name);

  boolean existsByName(RoleName name);
}
