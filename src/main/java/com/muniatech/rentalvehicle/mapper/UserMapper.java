package com.muniatech.rentalvehicle.mapper;

import com.muniatech.rentalvehicle.dto.UserRequest;
import com.muniatech.rentalvehicle.dto.UserResponse;
import com.muniatech.rentalvehicle.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

  public User toEntity(UserRequest request) {
    return User.builder()
        .firstname(request.firstname())
        .lastname(request.lastname())
        .email(request.email())
        // Plus tard : passwordEncoder.encode(request.password())
        .password(request.password())
        .build();
  }

  public UserResponse toResponse(User user) {
    return new UserResponse(
        user.getId(),
        user.getFirstname(),
        user.getLastname(),
        user.getEmail(),
        user.getCreatedAt(),
        user.getUpdatedAt()
    );
  }
}