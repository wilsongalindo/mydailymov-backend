package com.mydailymov.service;

import com.mydailymov.exception.ErrorCodes;
import com.mydailymov.exception.ErrorMessages;
import com.mydailymov.model.DTO.AuthResponse;
import com.mydailymov.model.DTO.LoginRequest;
import com.mydailymov.model.DTO.RegisterRequest;
import com.mydailymov.model.User;
import com.mydailymov.repository.UserRepository;
import com.mydailymov.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {

        String email = request.getUsername().trim().toLowerCase();

        if (userRepository.existsByUsername(email)) {
            throw new RuntimeException(ErrorCodes.EMAIL_EXISTS);
        }

        User user = new User();
        user.setUsername(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User saved = userRepository.save(user);

        return new AuthResponse(saved.getUsername(), null);
    }

    public AuthResponse login(LoginRequest request) {

        String email = request.getUsername().trim().toLowerCase();

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, request.getPassword())
            );
        } catch (Exception ex) {
            throw new RuntimeException(ErrorCodes.INVALID_CREDENTIALS);
        }

        String token = jwtUtil.generateToken(email);

        return new AuthResponse(email, token);
    }
}