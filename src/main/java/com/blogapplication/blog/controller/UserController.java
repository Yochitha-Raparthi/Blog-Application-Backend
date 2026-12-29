
package com.blogapplication.blog.controller;

import org.springframework.web.bind.annotation.*;

import com.blogapplication.blog.dto.UpdateUserRequestDTO;
import com.blogapplication.blog.dto.UserResponseDTO;
import com.blogapplication.blog.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{userId}")
    public UserResponseDTO getUserProfile(
            @PathVariable Long userId) {
        return userService.getUserProfile(userId);
    }

    @PutMapping("/{userId}")
    public UserResponseDTO updateUserProfile(
            @PathVariable Long userId,
            @RequestBody UpdateUserRequestDTO dto) {
        return userService.updateUserProfile(userId, dto);
    }
}
