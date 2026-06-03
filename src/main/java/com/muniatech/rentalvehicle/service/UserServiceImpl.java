package com.muniatech.rentalvehicle.service;

import com.muniatech.rentalvehicle.dto.UserRequest;
import com.muniatech.rentalvehicle.dto.UserResponse;
import com.muniatech.rentalvehicle.entity.User;
import com.muniatech.rentalvehicle.exception.EmailAlreadyExistsException;
import com.muniatech.rentalvehicle.exception.ResourceNotFoundException;
import com.muniatech.rentalvehicle.mapper.UserMapper;
import com.muniatech.rentalvehicle.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;
  private final UserMapper userMapper;

  @Override
  public UserResponse create(UserRequest request) {
    if (userRepository.existsByEmail(request.email())) {
      throw new EmailAlreadyExistsException(
          "L'email '" + request.email() + "' est déjà utilisé");
    }
    User user = userMapper.toEntity(request);
    User saved = userRepository.save(user);
    return userMapper.toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public UserResponse findById(Long id) {
    User user = findUserOrThrow(id);
    return userMapper.toResponse(user);
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserResponse> findAll() {
    return userRepository.findAll()
        .stream()
        .map(userMapper::toResponse)
        .toList();
  }

  @Override
  public void delete(Long id) {
    User user = findUserOrThrow(id);
    userRepository.delete(user);
  }

  private User findUserOrThrow(Long id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Utilisateur non trouvé avec l'id : " + id));
  }
}