package com.ciphermind.ciphermind.service;

import com.ciphermind.ciphermind.dto.RegisterRequest;
import com.ciphermind.ciphermind.entity.User;
import com.ciphermind.ciphermind.repository.UserRepository;
import com.ciphermind.ciphermind.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.ciphermind.ciphermind.dto.LoginRequest;
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public User register(RegisterRequest request) {

    if(userRepository.existsByEmail(request.getEmail())) {
        throw new IllegalArgumentException("Email already exists");
    }

    User user = new User();

    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    return userRepository.save(user);
    
}
public String login(LoginRequest request) {

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    boolean matches =
            passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword());

    if (!matches) {
        throw new RuntimeException("Invalid password");
    }

    return jwtUtil.generateToken(user.getEmail());
}
}