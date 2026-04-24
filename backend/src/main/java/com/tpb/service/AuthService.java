package com.tpb.service;

import com.tpb.dto.AuthResponse;
import com.tpb.dto.LoginRequest;
import com.tpb.dto.RegisterRequest;
import com.tpb.entity.User;
import com.tpb.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import com.tpb.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email is already in use!");
        }

        User user = new User(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getEmail().toLowerCase().contains("admin") ? "ADMIN" : (request.getEmail().toLowerCase().contains("staff") ? "STAFF" : "VISITOR") // default role
        );

        userRepository.save(user);
        return new AuthResponse("User registered successfully!", null);
    }

    @org.springframework.transaction.annotation.Transactional
    public AuthResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated enumeration protection
        }

        User user = userOptional.get();
        
        // Administrative Check (Hard Ban)
        if (!user.isEnabled()) {
            throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated
        }

        // Temporal Cooldown Analysis Check (Soft Ban)
        if (user.getFailedLoginAttempts() >= 5) {
            if (user.getLastFailedAttempt() == null || java.time.Duration.between(user.getLastFailedAttempt(), java.time.Instant.now()).toMinutes() >= 15) {
                // Time served gracefully (or legacy row missing strict timestamp natively), native release
                user.setFailedLoginAttempts(0);
                user.setLastFailedAttempt(null);
                userRepository.save(user);
            } else {
                throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated Soft Lock
            }
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // Increment failed attempt block natively
            user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
            user.setLastFailedAttempt(java.time.Instant.now()); // Mark timestamp
            userRepository.save(user); 
            
            throw new IllegalArgumentException("Invalid credentials!");
        }

        // Successfully logged in - reset the counter natively to 0
        if (user.getFailedLoginAttempts() > 0) {
            user.setFailedLoginAttempts(0);
            user.setLastFailedAttempt(null);
            userRepository.save(user);
        }

        // Generate real JWT mapping natively
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return new AuthResponse("Login successful", token);
    }
}
