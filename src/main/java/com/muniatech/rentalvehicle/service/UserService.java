package com.muniatech.rentalvehicle.service;


import com.muniatech.rentalvehicle.dto.UserRequest;
import com.muniatech.rentalvehicle.dto.UserResponse;
import java.util.List;

public interface UserService {
  UserResponse create(UserRequest request);
  UserResponse findById(Long id);
  List<UserResponse> findAll();
  void delete(Long id);
}
