package com.schoolattendance.auth;

import com.schoolattendance.dto.AuthResponseDTO;
import com.schoolattendance.dto.LoginRequestDTO;
import com.schoolattendance.dto.RegisterRequestDTO;
import com.schoolattendance.dto.TokenRefreshRequestDTO;

/**
 * Interface for Authentication management (DIP).
 */
public interface AuthService {
    AuthResponseDTO register(RegisterRequestDTO request);
    AuthResponseDTO login(LoginRequestDTO request);
    AuthResponseDTO refreshToken(TokenRefreshRequestDTO request);
    void logout(String username);
}
