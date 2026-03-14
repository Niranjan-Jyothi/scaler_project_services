package org.example.userauthservice.dtos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DtoTest {

    // ==================== EMAIL DTO TESTS ====================

    @Test
    void emailDto_SetAndGetTo_ShouldWorkCorrectly() {
        // Arrange
        EmailDto emailDto = new EmailDto();
        String to = "recipient@example.com";

        // Act
        emailDto.setTo(to);

        // Assert
        assertEquals(to, emailDto.getTo());
    }

    @Test
    void emailDto_SetAndGetFrom_ShouldWorkCorrectly() {
        // Arrange
        EmailDto emailDto = new EmailDto();
        String from = "sender@example.com";

        // Act
        emailDto.setFrom(from);

        // Assert
        assertEquals(from, emailDto.getFrom());
    }

    @Test
    void emailDto_SetAndGetSubject_ShouldWorkCorrectly() {
        // Arrange
        EmailDto emailDto = new EmailDto();
        String subject = "Test Subject";

        // Act
        emailDto.setSubject(subject);

        // Assert
        assertEquals(subject, emailDto.getSubject());
    }

    @Test
    void emailDto_SetAndGetBody_ShouldWorkCorrectly() {
        // Arrange
        EmailDto emailDto = new EmailDto();
        String body = "This is the email body content.";

        // Act
        emailDto.setBody(body);

        // Assert
        assertEquals(body, emailDto.getBody());
    }

    @Test
    void emailDto_AllFieldsSetCorrectly() {
        // Arrange
        EmailDto emailDto = new EmailDto();

        // Act
        emailDto.setTo("to@example.com");
        emailDto.setFrom("from@example.com");
        emailDto.setSubject("Subject Line");
        emailDto.setBody("Email Body");

        // Assert
        assertEquals("to@example.com", emailDto.getTo());
        assertEquals("from@example.com", emailDto.getFrom());
        assertEquals("Subject Line", emailDto.getSubject());
        assertEquals("Email Body", emailDto.getBody());
    }

    @Test
    void emailDto_WithNullValues_ShouldAcceptNulls() {
        // Arrange
        EmailDto emailDto = new EmailDto();

        // Act
        emailDto.setTo(null);
        emailDto.setFrom(null);
        emailDto.setSubject(null);
        emailDto.setBody(null);

        // Assert
        assertNull(emailDto.getTo());
        assertNull(emailDto.getFrom());
        assertNull(emailDto.getSubject());
        assertNull(emailDto.getBody());
    }

    // ==================== LOGIN REQUEST DTO TESTS ====================

    @Test
    void loginRequestDto_SetAndGetEmail_ShouldWorkCorrectly() {
        // Arrange
        LoginRequestDto loginDto = new LoginRequestDto();
        String email = "user@example.com";

        // Act
        loginDto.setEmail(email);

        // Assert
        assertEquals(email, loginDto.getEmail());
    }

    @Test
    void loginRequestDto_SetAndGetPassword_ShouldWorkCorrectly() {
        // Arrange
        LoginRequestDto loginDto = new LoginRequestDto();
        String password = "securePassword123";

        // Act
        loginDto.setPassword(password);

        // Assert
        assertEquals(password, loginDto.getPassword());
    }

    @Test
    void loginRequestDto_AllFieldsSetCorrectly() {
        // Arrange
        LoginRequestDto loginDto = new LoginRequestDto();

        // Act
        loginDto.setEmail("test@example.com");
        loginDto.setPassword("password123");

        // Assert
        assertEquals("test@example.com", loginDto.getEmail());
        assertEquals("password123", loginDto.getPassword());
    }

    @Test
    void loginRequestDto_WithNullValues_ShouldAcceptNulls() {
        // Arrange
        LoginRequestDto loginDto = new LoginRequestDto();

        // Act
        loginDto.setEmail(null);
        loginDto.setPassword(null);

        // Assert
        assertNull(loginDto.getEmail());
        assertNull(loginDto.getPassword());
    }

    // ==================== SIGNUP REQUEST DTO TESTS ====================

    @Test
    void signupRequestDto_SetAndGetEmail_ShouldWorkCorrectly() {
        // Arrange
        SignupRequestDto signupDto = new SignupRequestDto();
        String email = "newuser@example.com";

        // Act
        signupDto.setEmail(email);

        // Assert
        assertEquals(email, signupDto.getEmail());
    }

    @Test
    void signupRequestDto_SetAndGetName_ShouldWorkCorrectly() {
        // Arrange
        SignupRequestDto signupDto = new SignupRequestDto();
        String name = "John Doe";

        // Act
        signupDto.setName(name);

        // Assert
        assertEquals(name, signupDto.getName());
    }

    @Test
    void signupRequestDto_SetAndGetPassword_ShouldWorkCorrectly() {
        // Arrange
        SignupRequestDto signupDto = new SignupRequestDto();
        String password = "newPassword123";

        // Act
        signupDto.setPassword(password);

        // Assert
        assertEquals(password, signupDto.getPassword());
    }

    @Test
    void signupRequestDto_AllFieldsSetCorrectly() {
        // Arrange
        SignupRequestDto signupDto = new SignupRequestDto();

        // Act
        signupDto.setEmail("signup@example.com");
        signupDto.setName("New User");
        signupDto.setPassword("signupPass");

        // Assert
        assertEquals("signup@example.com", signupDto.getEmail());
        assertEquals("New User", signupDto.getName());
        assertEquals("signupPass", signupDto.getPassword());
    }

    @Test
    void signupRequestDto_WithNullValues_ShouldAcceptNulls() {
        // Arrange
        SignupRequestDto signupDto = new SignupRequestDto();

        // Act
        signupDto.setEmail(null);
        signupDto.setName(null);
        signupDto.setPassword(null);

        // Assert
        assertNull(signupDto.getEmail());
        assertNull(signupDto.getName());
        assertNull(signupDto.getPassword());
    }

    // ==================== USER DTO TESTS ====================

    @Test
    void userDto_SetAndGetId_ShouldWorkCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        Long id = 1L;

        // Act
        userDto.setId(id);

        // Assert
        assertEquals(id, userDto.getId());
    }

    @Test
    void userDto_SetAndGetName_ShouldWorkCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        String name = "Test User";

        // Act
        userDto.setName(name);

        // Assert
        assertEquals(name, userDto.getName());
    }

    @Test
    void userDto_SetAndGetEmail_ShouldWorkCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        String email = "dto@example.com";

        // Act
        userDto.setEmail(email);

        // Assert
        assertEquals(email, userDto.getEmail());
    }

    @Test
    void userDto_AllFieldsSetCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();

        // Act
        userDto.setId(100L);
        userDto.setName("Complete User");
        userDto.setEmail("complete@example.com");

        // Assert
        assertEquals(100L, userDto.getId());
        assertEquals("Complete User", userDto.getName());
        assertEquals("complete@example.com", userDto.getEmail());
    }

    @Test
    void userDto_WithNullValues_ShouldAcceptNulls() {
        // Arrange
        UserDto userDto = new UserDto();

        // Act
        userDto.setId(null);
        userDto.setName(null);
        userDto.setEmail(null);

        // Assert
        assertNull(userDto.getId());
        assertNull(userDto.getName());
        assertNull(userDto.getEmail());
    }

    @Test
    void userDto_WithMaxLongId_ShouldWorkCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();

        // Act
        userDto.setId(Long.MAX_VALUE);

        // Assert
        assertEquals(Long.MAX_VALUE, userDto.getId());
    }

    // ==================== VALIDATE TOKEN DTO TESTS ====================

    @Test
    void validateTokenDto_SetAndGetToken_ShouldWorkCorrectly() {
        // Arrange
        ValidateTokenDto validateDto = new ValidateTokenDto();
        String token = "jwt.token.string";

        // Act
        validateDto.setToken(token);

        // Assert
        assertEquals(token, validateDto.getToken());
    }

    @Test
    void validateTokenDto_WithNullToken_ShouldAcceptNull() {
        // Arrange
        ValidateTokenDto validateDto = new ValidateTokenDto();

        // Act
        validateDto.setToken(null);

        // Assert
        assertNull(validateDto.getToken());
    }

    @Test
    void validateTokenDto_WithEmptyToken_ShouldAcceptEmpty() {
        // Arrange
        ValidateTokenDto validateDto = new ValidateTokenDto();

        // Act
        validateDto.setToken("");

        // Assert
        assertEquals("", validateDto.getToken());
    }

    @Test
    void validateTokenDto_WithLongToken_ShouldAcceptLongString() {
        // Arrange
        ValidateTokenDto validateDto = new ValidateTokenDto();
        String longToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c";

        // Act
        validateDto.setToken(longToken);

        // Assert
        assertEquals(longToken, validateDto.getToken());
    }
}
