package com.blogapplication.blog.service;

import org.springframework.stereotype.Service;

import com.blogapplication.blog.dto.RegisterRequestDTO;
import com.blogapplication.blog.dto.UpdateUserRequestDTO;
import com.blogapplication.blog.dto.UserResponseDTO;


public interface UserService {
    
	 UserResponseDTO registerUser(RegisterRequestDTO u);
	 UserResponseDTO getUserProfile(Long userId);
	 UserResponseDTO updateUserProfile(Long userId, UpdateUserRequestDTO dto);
}
