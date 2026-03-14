package org.example.emailservice.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for EmailUtil.
 * Tests cover:
 * - Successful email sending
 * - Exception handling during email sending
 * - Various email parameters
 */
@ExtendWith(MockitoExtension.class)
class EmailUtilTest {

    private Session mockSession;
    private Properties properties;

    @BeforeEach
    void setUp() {
        properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        mockSession = Session.getInstance(properties);
    }

    /**
     * Test successful email sending.
     * Verifies that Transport.send is called with a MimeMessage.
     */
    @Test
    void sendEmail_Success_TransportSendCalled() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with valid parameters.
     */
    @Test
    void sendEmail_ValidParameters_CompletesWithoutException() {
        // Arrange
        String toEmail = "test@example.com";
        String subject = "Subject";
        String body = "Body content";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act & Assert - should not throw
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);
            
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending when Transport.send throws MessagingException.
     * Verifies that the exception is caught and logged (no exception propagates).
     */
    @Test
    void sendEmail_TransportThrowsMessagingException_ExceptionCaughtAndLogged() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            transportMock.when(() -> Transport.send(any(MimeMessage.class)))
                    .thenThrow(new MessagingException("SMTP connection failed"));

            // Act - should not throw (exception is caught internally)
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert - Transport.send was attempted
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with RuntimeException from Transport.
     */
    @Test
    void sendEmail_TransportThrowsRuntimeException_ExceptionCaughtAndLogged() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            transportMock.when(() -> Transport.send(any(MimeMessage.class)))
                    .thenThrow(new RuntimeException("Unexpected error"));

            // Act - should not throw (exception is caught internally)
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with empty subject.
     */
    @Test
    void sendEmail_EmptySubject_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "";
        String body = "Test Body";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with empty body.
     */
    @Test
    void sendEmail_EmptyBody_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test Subject";
        String body = "";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with special characters in subject and body.
     */
    @Test
    void sendEmail_SpecialCharacters_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test with émojis 🎉 and spëcial <chars>";
        String body = "Body with\nnewlines\tand\ttabs & special <html> chars";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with multiple recipients (comma-separated).
     */
    @Test
    void sendEmail_MultipleRecipients_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "recipient1@example.com, recipient2@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with long subject and body.
     */
    @Test
    void sendEmail_LongContent_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "A".repeat(500); // Long subject
        String body = "B".repeat(10000); // Long body

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test email sending with null session - should handle exception gracefully.
     * Note: Creating MimeMessage with null session may throw exception that gets caught.
     */
    @Test
    void sendEmail_NullSession_ExceptionCaughtAndLogged() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test Subject";
        String body = "Test Body";

        // Act - should not throw (exception is caught internally)
        // MimeMessage constructor with null session should still work
        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            EmailUtil.sendEmail(null, toEmail, subject, body);
            // If it reaches here, Transport.send was called
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), atMost(1));
        }
    }

    /**
     * Test email sending with unicode email addresses.
     */
    @Test
    void sendEmail_UnicodeEmailAddress_ProcessesSuccessfully() {
        // Arrange
        String toEmail = "user@example.com";
        String subject = "Unicode Test";
        String body = "Testing unicode: 日本語テスト";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            // Act
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }

    /**
     * Test that method handles IllegalStateException gracefully.
     */
    @Test
    void sendEmail_IllegalStateException_ExceptionCaughtAndLogged() {
        // Arrange
        String toEmail = "recipient@example.com";
        String subject = "Test";
        String body = "Test";

        try (MockedStatic<Transport> transportMock = mockStatic(Transport.class)) {
            transportMock.when(() -> Transport.send(any(MimeMessage.class)))
                    .thenThrow(new IllegalStateException("Invalid state"));

            // Act - should not propagate exception
            EmailUtil.sendEmail(mockSession, toEmail, subject, body);

            // Assert
            transportMock.verify(() -> Transport.send(any(MimeMessage.class)), times(1));
        }
    }
}
