package com.schoolattendance.auth;

import com.schoolattendance.exception.GlobalExceptionHandler;
import com.schoolattendance.dto.AuthResponseDTO;
import com.schoolattendance.dto.TokenRefreshRequestDTO;
import com.schoolattendance.security.JwtAuthenticationFilter;
import com.schoolattendance.security.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AuthController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class})
class AuthRefreshControllerTest {

    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @MockBean
    private JwtService jwtService;

    @Autowired
    private ObjectMapper objectMapper;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders
                .standaloneSetup(new AuthController(authService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void refreshToken_ValidToken_Returns200() throws Exception {
        TokenRefreshRequestDTO request = new TokenRefreshRequestDTO();
        request.setRefreshToken("valid-refresh-token");

        AuthResponseDTO response = new AuthResponseDTO.Builder()
                .setToken("new-access-token")
                .setRefreshToken("new-refresh-token")
                .setUsername("user")
                .setRole("ADMIN")
                .build();

        when(authService.refreshToken(any(TokenRefreshRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/auth/refresh")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("new-access-token"))
                .andExpect(jsonPath("$.refreshToken").value("new-refresh-token"));
    }

    @Test
    void logout_Success_Returns204() throws Exception {
        mockMvc.perform(post("/auth/logout")
                        .with(csrf())
                        .principal(new org.springframework.security.authentication.UsernamePasswordAuthenticationToken("testuser", null)))
                .andExpect(status().isNoContent());

        verify(authService).logout("testuser");
    }
}
