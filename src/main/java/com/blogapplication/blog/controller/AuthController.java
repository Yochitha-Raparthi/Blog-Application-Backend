
package com.blogapplication.blog.controller;

import org.springframework.web.bind.annotation.*;

import com.blogapplication.blog.dto.LoginRequestDTO;
import com.blogapplication.blog.dto.LoginResponseDTO;
import com.blogapplication.blog.dto.RegisterRequestDTO;
import com.blogapplication.blog.dto.UserResponseDTO;
import com.blogapplication.blog.service.AuthService;
import com.blogapplication.blog.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(
            UserService userService,
            AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public UserResponseDTO register(
            @RequestBody RegisterRequestDTO dto) {
        return userService.registerUser(dto);
    }

    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO dto) {
        return authService.login(dto);
    }
}
