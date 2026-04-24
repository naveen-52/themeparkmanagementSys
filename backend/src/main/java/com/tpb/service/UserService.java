package com.tpb.service;

import com.tpb.dto.RoleUpdateRequest;
import com.tpb.dto.UserDto;
import com.tpb.entity.User;
import com.tpb.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserDto(u.getId(), u.getName(), u.getEmail(), u.getRole(), u.isEnabled()))
                .collect(Collectors.toList());
    }

    public UserDto updateUserRole(Long id, RoleUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setRole(request.getRole());
        userRepository.save(user);
        return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.isEnabled());
    }
}
