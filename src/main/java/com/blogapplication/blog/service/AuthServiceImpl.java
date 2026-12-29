
package com.blogapplication.blog.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.blogapplication.blog.dto.LoginRequestDTO;
import com.blogapplication.blog.dto.LoginResponseDTO;
import com.blogapplication.blog.model.User;
import com.blogapplication.blog.repo.UserRepository;
import com.blogapplication.blog.security.JwtService;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthServiceImpl(
            AuthenticationManager authenticationManager,
            UserRepository userRepository,
            JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO dto) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                dto.getEmail(),
                dto.getPassword()
            )
        );

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponseDTO(
            user.getUserId(),
            user.getName(),
            user.getEmail(),
            token
        );
    }
}
