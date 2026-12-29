
package com.blogapplication.blog.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.blogapplication.blog.dto.RegisterRequestDTO;
import com.blogapplication.blog.dto.UpdateUserRequestDTO;
import com.blogapplication.blog.dto.UserResponseDTO;
import com.blogapplication.blog.exception.EmailAlreadyExistsException;
import com.blogapplication.blog.exception.UserNotFoundException;
import com.blogapplication.blog.model.User;
import com.blogapplication.blog.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepo,
            PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    private User getLoggedInUser() {

        Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || "anonymousUser".equals(auth.getPrincipal())) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "User is not authenticated");
        }

        return userRepo.findByEmail(auth.getName())
            .orElseThrow(() ->
                new UserNotFoundException("User not found"));
    }

    @Override
    public UserResponseDTO registerUser(RegisterRequestDTO u) {

        if (userRepo.existsByEmail(u.getEmail())) {
            throw new EmailAlreadyExistsException("User already exists");
        }

        User user = new User();
        user.setName(u.getName());
        user.setEmail(u.getEmail());
        user.setPassword(passwordEncoder.encode(u.getPassword()));

        User savedUser = userRepo.save(user);

        return new UserResponseDTO(
            savedUser.getUserId(),
            savedUser.getName(),
            savedUser.getEmail()
        );
    }

    @Override
    public UserResponseDTO getUserProfile(Long userId) {

        User user = userRepo.findById(userId)
            .orElseThrow(() ->
                new UserNotFoundException("User not found"));

        return new UserResponseDTO(
            user.getUserId(),
            user.getName(),
            user.getEmail()
        );
    }

    @Override
    public UserResponseDTO updateUserProfile(
            Long userId, UpdateUserRequestDTO dto) {

        User loggedInUser = getLoggedInUser();

        // Verify ownership
        if (!loggedInUser.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot update another user's profile"
            );
        }

        if (userRepo.existsByEmailAndUserIdNot(
                dto.getEmail(), userId)) {
            throw new EmailAlreadyExistsException(
                "Email already registered");
        }

        loggedInUser.setEmail(dto.getEmail());
        loggedInUser.setName(dto.getName());

        User savedUser = userRepo.save(loggedInUser);

        return new UserResponseDTO(
            savedUser.getUserId(),
            savedUser.getName(),
            savedUser.getEmail()
        );
    }
}
