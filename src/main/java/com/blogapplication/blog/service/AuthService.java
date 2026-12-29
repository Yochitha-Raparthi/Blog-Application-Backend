
package com.blogapplication.blog.service;

import com.blogapplication.blog.dto.LoginRequestDTO;
import com.blogapplication.blog.dto.LoginResponseDTO;

public interface AuthService {

    LoginResponseDTO login(LoginRequestDTO dto);
}
