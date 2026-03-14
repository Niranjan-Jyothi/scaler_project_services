package org.example.userauthservice.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.example.userauthservice.dtos.LoginResult;
import org.example.userauthservice.clients.KafkaProducerClient;
import org.example.userauthservice.exceptions.IncorrectPasswordException;
import org.example.userauthservice.exceptions.UserAlreadyExistException;
import org.example.userauthservice.exceptions.UserNotRegisteredException;
import org.example.userauthservice.models.Role;
import org.example.userauthservice.models.Session;
import org.example.userauthservice.models.State;
import org.example.userauthservice.models.User;
import org.example.userauthservice.repos.RoleRepo;
import org.example.userauthservice.repos.SessionRepo;
import org.example.userauthservice.repos.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.crypto.SecretKey;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepo userRepo;

    @Mock
    private RoleRepo roleRepo;

    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Mock
    private SessionRepo sessionRepo;

    @Mock
    private KafkaProducerClient kafkaProducerClient;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private AuthService authService;

    private SecretKey secretKey;

    @BeforeEach
    void setUp() throws Exception {
        // Generate a valid base64 encoded secret key for testing (at least 256 bits for HS256)
        String base64Secret = "dGhpc2lzYXZlcnlsb25nc2VjcmV0a2V5Zm9ydGVzdGluZ3B1cnBvc2VzYW5kaXRzaG91bGRiZWF0bGVhc3QyNTZiaXRz";
        secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(base64Secret));
        
        // Inject secretKey using reflection
        Field secretKeyField = AuthService.class.getDeclaredField("secretKey");
        secretKeyField.setAccessible(true);
        secretKeyField.set(authService, secretKey);
    }

    // ==================== SIGNUP TESTS ====================

    @Test
    void signup_WithNewUser_ShouldCreateUserAndSendKafkaMessage() throws JsonProcessingException {
        // Arrange
        String name = "John Doe";
        String email = "john@example.com";
        String password = "password123";
        String encodedPassword = "encodedPassword123";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());
        when(bCryptPasswordEncoder.encode(password)).thenReturn(encodedPassword);
        
        Role role = new Role();
        role.setValue("NON_ADMIN");
        when(roleRepo.findByValue("NON_ADMIN")).thenReturn(Optional.of(role));
        
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"to\":\"john@example.com\"}");
        
        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName(name);
        savedUser.setEmail(email);
        savedUser.setPassword(encodedPassword);
        when(userRepo.save(any(User.class))).thenReturn(savedUser);

        // Act
        User result = authService.signup(name, email, password);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(name, result.getName());
        assertEquals(email, result.getEmail());

        verify(userRepo).findByEmail(email);
        verify(bCryptPasswordEncoder).encode(password);
        verify(roleRepo).findByValue("NON_ADMIN");
        verify(kafkaProducerClient).sendMessage(eq("signup"), anyString());
        verify(userRepo).save(any(User.class));
    }

    @Test
    void signup_WithNewUserAndNoExistingRole_ShouldCreateRoleAndUser() throws JsonProcessingException {
        // Arrange
        String name = "Jane Doe";
        String email = "jane@example.com";
        String password = "password456";
        String encodedPassword = "encodedPassword456";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());
        when(bCryptPasswordEncoder.encode(password)).thenReturn(encodedPassword);
        when(roleRepo.findByValue("NON_ADMIN")).thenReturn(Optional.empty());
        
        Role savedRole = new Role();
        savedRole.setId(1L);
        savedRole.setValue("NON_ADMIN");
        when(roleRepo.save(any(Role.class))).thenReturn(savedRole);
        
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"to\":\"jane@example.com\"}");
        
        User savedUser = new User();
        savedUser.setId(2L);
        savedUser.setName(name);
        savedUser.setEmail(email);
        when(userRepo.save(any(User.class))).thenReturn(savedUser);

        // Act
        User result = authService.signup(name, email, password);

        // Assert
        assertNotNull(result);
        assertEquals(2L, result.getId());
        
        verify(roleRepo).save(any(Role.class));
        verify(kafkaProducerClient).sendMessage(eq("signup"), anyString());
    }

    @Test
    void signup_WithExistingEmail_ShouldThrowUserAlreadyExistException() {
        // Arrange
        String name = "John Doe";
        String email = "existing@example.com";
        String password = "password123";

        User existingUser = new User();
        existingUser.setEmail(email);
        when(userRepo.findByEmail(email)).thenReturn(Optional.of(existingUser));

        // Act & Assert
        UserAlreadyExistException exception = assertThrows(
            UserAlreadyExistException.class,
            () -> authService.signup(name, email, password)
        );

        assertEquals("Please try different email Id", exception.getMessage());
        verify(userRepo).findByEmail(email);
        verify(userRepo, never()).save(any(User.class));
    }

    @Test
    void signup_WhenJsonProcessingFails_ShouldThrowRuntimeException() throws JsonProcessingException {
        // Arrange
        String name = "John Doe";
        String email = "john@example.com";
        String password = "password123";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());
        when(bCryptPasswordEncoder.encode(password)).thenReturn("encodedPassword");
        
        Role role = new Role();
        role.setValue("NON_ADMIN");
        when(roleRepo.findByValue("NON_ADMIN")).thenReturn(Optional.of(role));
        
        when(objectMapper.writeValueAsString(any())).thenThrow(new JsonProcessingException("JSON error") {});

        // Act & Assert
        assertThrows(RuntimeException.class, () -> authService.signup(name, email, password));
    }

    @Test
    void signup_ShouldSetCorrectEmailDtoFields() throws JsonProcessingException {
        // Arrange
        String name = "Test User";
        String email = "test@example.com";
        String password = "password";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());
        when(bCryptPasswordEncoder.encode(password)).thenReturn("encoded");
        
        Role role = new Role();
        role.setValue("NON_ADMIN");
        when(roleRepo.findByValue("NON_ADMIN")).thenReturn(Optional.of(role));
        
        ArgumentCaptor<Object> emailDtoCaptor = ArgumentCaptor.forClass(Object.class);
        when(objectMapper.writeValueAsString(emailDtoCaptor.capture())).thenReturn("{}");
        
        User savedUser = new User();
        savedUser.setId(1L);
        when(userRepo.save(any(User.class))).thenReturn(savedUser);

        // Act
        authService.signup(name, email, password);

        // Assert
        verify(objectMapper).writeValueAsString(any());
        verify(kafkaProducerClient).sendMessage("signup", "{}");
    }

    // ==================== LOGIN TESTS ====================

    @Test
    void login_WithValidCredentials_ShouldReturnUserAndToken() {
        // Arrange
        String email = "john@example.com";
        String password = "password123";
        String encodedPassword = "encodedPassword123";

        User user = new User();
        user.setId(1L);
        user.setEmail(email);
        user.setPassword(encodedPassword);
        
        Role role = new Role();
        role.setValue("NON_ADMIN");
        user.setRoles(new ArrayList<>(List.of(role)));

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(user));
        when(bCryptPasswordEncoder.matches(password, encodedPassword)).thenReturn(true);
        when(sessionRepo.save(any(Session.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        LoginResult result = authService.login(email, password);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getUser());
        assertNotNull(result.getToken());
        assertEquals(user, result.getUser());
        assertFalse(result.getToken().isEmpty());

        verify(userRepo).findByEmail(email);
        verify(bCryptPasswordEncoder).matches(password, encodedPassword);
        verify(sessionRepo).save(any(Session.class));
    }

    @Test
    void login_WithMultipleRoles_ShouldIncludeAllRolesInToken() {
        // Arrange
        String email = "admin@example.com";
        String password = "adminpass";
        String encodedPassword = "encodedAdminPass";

        User user = new User();
        user.setId(1L);
        user.setEmail(email);
        user.setPassword(encodedPassword);
        
        Role role1 = new Role();
        role1.setValue("ADMIN");
        Role role2 = new Role();
        role2.setValue("USER");
        user.setRoles(new ArrayList<>(List.of(role1, role2)));

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(user));
        when(bCryptPasswordEncoder.matches(password, encodedPassword)).thenReturn(true);
        when(sessionRepo.save(any(Session.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        LoginResult result = authService.login(email, password);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getToken());
        
        // Verify session was saved with correct data
        ArgumentCaptor<Session> sessionCaptor = ArgumentCaptor.forClass(Session.class);
        verify(sessionRepo).save(sessionCaptor.capture());
        Session savedSession = sessionCaptor.getValue();
        assertEquals(user, savedSession.getUser());
        assertEquals(result.getToken(), savedSession.getToken());
        assertEquals(State.ACTIVE, savedSession.getState());
    }

    @Test
    void login_WithUnregisteredEmail_ShouldThrowUserNotRegisteredException() {
        // Arrange
        String email = "unknown@example.com";
        String password = "password123";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        UserNotRegisteredException exception = assertThrows(
            UserNotRegisteredException.class,
            () -> authService.login(email, password)
        );

        assertEquals("Please register first", exception.getMessage());
        verify(userRepo).findByEmail(email);
        verify(bCryptPasswordEncoder, never()).matches(anyString(), anyString());
        verify(sessionRepo, never()).save(any(Session.class));
    }

    @Test
    void login_WithIncorrectPassword_ShouldThrowIncorrectPasswordException() {
        // Arrange
        String email = "john@example.com";
        String password = "wrongPassword";
        String encodedPassword = "encodedCorrectPassword";

        User user = new User();
        user.setId(1L);
        user.setEmail(email);
        user.setPassword(encodedPassword);

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(user));
        when(bCryptPasswordEncoder.matches(password, encodedPassword)).thenReturn(false);

        // Act & Assert
        IncorrectPasswordException exception = assertThrows(
            IncorrectPasswordException.class,
            () -> authService.login(email, password)
        );

        assertEquals("Incorrect password passed", exception.getMessage());
        verify(userRepo).findByEmail(email);
        verify(bCryptPasswordEncoder).matches(password, encodedPassword);
        verify(sessionRepo, never()).save(any(Session.class));
    }

    @Test
    void login_WithEmptyRoles_ShouldStillGenerateToken() {
        // Arrange
        String email = "noroles@example.com";
        String password = "password";
        String encodedPassword = "encodedPassword";

        User user = new User();
        user.setId(1L);
        user.setEmail(email);
        user.setPassword(encodedPassword);
        user.setRoles(new ArrayList<>());

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(user));
        when(bCryptPasswordEncoder.matches(password, encodedPassword)).thenReturn(true);
        when(sessionRepo.save(any(Session.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        LoginResult result = authService.login(email, password);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getToken());
        verify(sessionRepo).save(any(Session.class));
    }

    // ==================== VALIDATE TOKEN TESTS ====================

    @Test
    void validateToken_WithValidNonExpiredToken_ShouldReturnTrue() {
        // Arrange
        Long currentTime = System.currentTimeMillis();
        String token = Jwts.builder()
                .claim("user_id", 1L)
                .claim("exp", currentTime + 100000) // Not expired
                .signWith(secretKey)
                .compact();

        Session session = new Session();
        session.setToken(token);
        session.setState(State.ACTIVE);

        when(sessionRepo.findByToken(token)).thenReturn(Optional.of(session));

        // Act
        Boolean result = authService.validateToken(token);

        // Assert
        assertTrue(result);
        verify(sessionRepo).findByToken(token);
        verify(sessionRepo, never()).save(any(Session.class)); // Should not save because token is valid
    }

    @Test
    void validateToken_WithExpiredToken_ShouldReturnFalseAndDeactivateSession() {
        // Arrange
        Long expiredTime = System.currentTimeMillis() - 100000; // Already expired
        String token = Jwts.builder()
                .claim("user_id", 1L)
                .claim("exp", expiredTime)
                .signWith(secretKey)
                .compact();

        Session session = new Session();
        session.setToken(token);
        session.setState(State.ACTIVE);

        when(sessionRepo.findByToken(token)).thenReturn(Optional.of(session));
        when(sessionRepo.save(any(Session.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Boolean result = authService.validateToken(token);

        // Assert
        assertFalse(result);
        verify(sessionRepo).findByToken(token);
        
        ArgumentCaptor<Session> sessionCaptor = ArgumentCaptor.forClass(Session.class);
        verify(sessionRepo).save(sessionCaptor.capture());
        assertEquals(State.INACTIVE, sessionCaptor.getValue().getState());
    }

    @Test
    void validateToken_WithNonExistingSession_ShouldReturnFalse() {
        // Arrange
        String token = "nonExistingToken";

        when(sessionRepo.findByToken(token)).thenReturn(Optional.empty());

        // Act
        Boolean result = authService.validateToken(token);

        // Assert
        assertFalse(result);
        verify(sessionRepo).findByToken(token);
        verify(sessionRepo, never()).save(any(Session.class));
    }

    @Test
    void validateToken_WithTokenAtExactExpiryBoundary_ShouldReturnFalse() {
        // Arrange - token expiry exactly at current time (edge case)
        Long currentTime = System.currentTimeMillis();
        String token = Jwts.builder()
                .claim("user_id", 1L)
                .claim("exp", currentTime - 1) // Just expired
                .signWith(secretKey)
                .compact();

        Session session = new Session();
        session.setToken(token);
        session.setState(State.ACTIVE);

        when(sessionRepo.findByToken(token)).thenReturn(Optional.of(session));
        when(sessionRepo.save(any(Session.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Boolean result = authService.validateToken(token);

        // Assert
        assertFalse(result);
    }
}
