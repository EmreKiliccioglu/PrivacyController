package com.emre.privacycontrol.service.impl;

import com.emre.privacycontrol.dto.request.LoginRequestDto;
import com.emre.privacycontrol.dto.response.LoginResponseDto;
import com.emre.privacycontrol.entity.UserEntity;
import com.emre.privacycontrol.repository.UserRepository;
import com.emre.privacycontrol.security.JwtTokenProvider;
import com.emre.privacycontrol.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {


        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("Incoming password: " + request.getPassword());
        System.out.println("Stored hash: " + user.getPassword());
        System.out.println("Matches: " + passwordEncoder.matches(request.getPassword(), user.getPassword()));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtTokenProvider.generateToken(user);

        return new LoginResponseDto(user.getId(), user.getEmail(), token);
    }
}
