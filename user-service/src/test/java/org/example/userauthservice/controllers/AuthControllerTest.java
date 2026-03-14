package org.example.userauthservice.controllers;

import org.example.userauthservice.dtos.LoginResult;
import org.example.userauthservice.dtos.LoginRequestDto;
import org.example.userauthservice.dtos.SignupRequestDto;
import org.example.userauthservice.dtos.ValidateTokenDto;
import org.example.userauthservice.models.User;
import org.example.userauthservice.services.IAuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private IAuthService authService;

    @InjectMocks
    private AuthController authController;

    // ==================== SIGNUP TESTS ====================

    @Test
    void signup_WithValidRequest_ShouldReturnCreatedUserDto() {
        // Arrange
        SignupRequestDto signupRequest = new SignupRequestDto();
        signupRequest.setName("John Doe");
        signupRequest.setEmail("john@example.com");
        signupRequest.setPassword("password123");

        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");

        when(authService.signup("John Doe", "john@example.com", "password123")).thenReturn(user);

        // Act
        ResponseEntity<?> response = authController.signup(signupRequest);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        verify(authService).signup("John Doe", "john@example.com", "password123");
    }

    @Test
    void signup_ShouldMapUserToUserDto() {
        // Arrange
        SignupRequestDto signupRequest = new SignupRequestDto();
        signupRequest.setName("Jane Doe");
        signupRequest.setEmail("jane@example.com");
        signupRequest.setPassword("pass456");

        User user = new User();
        user.setId(2L);
        user.setName("Jane Doe");
        user.setEmail("jane@example.com");

        when(authService.signup(anyString(), anyString(), anyString())).thenReturn(user);

        // Act
        ResponseEntity<?> response = authController.signup(signupRequest);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    // ==================== LOGIN TESTS ====================

    @Test
    void login_WithValidCredentials_ShouldReturnUserDtoWithTokenInHeader() {
        // Arrange
        LoginRequestDto loginRequest = new LoginRequestDto();
        loginRequest.setEmail("john@example.com");
        loginRequest.setPassword("password123");

        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");

        String token = "jwt.token.here";
        LoginResult loginResult = new LoginResult(user, token);

        when(authService.login("john@example.com", "password123")).thenReturn(loginResult);

        // Act
        ResponseEntity<?> response = authController.login(loginRequest);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getHeaders().containsKey("Set-Cookie"));
        assertEquals(token, response.getHeaders().getFirst("Set-Cookie"));
        verify(authService).login("john@example.com", "password123");
    }

    @Test
    void login_ShouldSetCookieHeaderWithToken() {
        // Arrange
        LoginRequestDto loginRequest = new LoginRequestDto();
        loginRequest.setEmail("test@example.com");
        loginRequest.setPassword("testpass");

        User user = new User();
        user.setId(3L);
        user.setName("Test User");
        user.setEmail("test@example.com");

        String expectedToken = "expected.jwt.token";
        LoginResult loginResult = new LoginResult(user, expectedToken);

        when(authService.login(anyString(), anyString())).thenReturn(loginResult);

        // Act
        ResponseEntity<?> response = authController.login(loginRequest);

        // Assert
        assertEquals(expectedToken, response.getHeaders().getFirst("Set-Cookie"));
    }

    // ==================== VALIDATE TOKEN TESTS ====================

    @Test
    void validateToken_WithValidToken_ShouldReturnOk() {
        // Arrange
        ValidateTokenDto validateTokenDto = new ValidateTokenDto();
        validateTokenDto.setToken("valid.jwt.token");

        when(authService.validateToken("valid.jwt.token")).thenReturn(true);

        // Act
        ResponseEntity<Void> response = authController.validateToken(validateTokenDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(authService).validateToken("valid.jwt.token");
    }

    @Test
    void validateToken_WithInvalidToken_ShouldReturnBadRequest() {
        // Arrange
        ValidateTokenDto validateTokenDto = new ValidateTokenDto();
        validateTokenDto.setToken("invalid.jwt.token");

        when(authService.validateToken("invalid.jwt.token")).thenReturn(false);

        // Act
        ResponseEntity<Void> response = authController.validateToken(validateTokenDto);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(authService).validateToken("invalid.jwt.token");
    }

    @Test
    void validateToken_WithExpiredToken_ShouldReturnBadRequest() {
        // Arrange
        ValidateTokenDto validateTokenDto = new ValidateTokenDto();
        validateTokenDto.setToken("expired.jwt.token");

        when(authService.validateToken("expired.jwt.token")).thenReturn(false);

        // Act
        ResponseEntity<Void> response = authController.validateToken(validateTokenDto);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void validateToken_WithNullToken_ShouldCallServiceWithNull() {
        // Arrange
        ValidateTokenDto validateTokenDto = new ValidateTokenDto();
        validateTokenDto.setToken(null);

        when(authService.validateToken(null)).thenReturn(false);

        // Act
        ResponseEntity<Void> response = authController.validateToken(validateTokenDto);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(authService).validateToken(null);
    }
}
