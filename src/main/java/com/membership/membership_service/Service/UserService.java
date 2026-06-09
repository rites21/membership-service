package com.membership.membership_service.Service;

import org.springframework.stereotype.Service;

import com.membership.membership_service.DTOs.CreateUserRequest;
import com.membership.membership_service.DTOs.UserResponse;
import com.membership.membership_service.Entity.User;
import com.membership.membership_service.Exception.BusinessException;
import com.membership.membership_service.Exception.ResourceNotFoundException;
import com.membership.membership_service.Repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new BusinessException("Email already registered: " + request.email());
        }
        User user = User.builder().name(request.name()).email(request.email()).build();
        user = userRepository.save(user);
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public User getUserOrThrow(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }
}
