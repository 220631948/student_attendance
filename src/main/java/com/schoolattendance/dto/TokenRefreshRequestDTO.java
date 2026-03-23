package com.schoolattendance.dto;

/**
 * DTO for token refresh requests.
 */
public class TokenRefreshRequestDTO {
    private String refreshToken;

    public TokenRefreshRequestDTO() {}

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
}
