package org.example.emailservice.dtos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for EmailDto.
 * Tests cover all getters and setters for the Lombok-generated DTO.
 */
class EmailDtoTest {

    private EmailDto emailDto;

    @BeforeEach
    void setUp() {
        emailDto = new EmailDto();
    }

    /**
     * Test setting and getting the 'to' field.
     */
    @Test
    void setTo_AndGetTo_ReturnsCorrectValue() {
        // Arrange
        String expectedTo = "recipient@example.com";

        // Act
        emailDto.setTo(expectedTo);
        String actualTo = emailDto.getTo();

        // Assert
        assertEquals(expectedTo, actualTo);
    }

    /**
     * Test setting and getting the 'from' field.
     */
    @Test
    void setFrom_AndGetFrom_ReturnsCorrectValue() {
        // Arrange
        String expectedFrom = "sender@example.com";

        // Act
        emailDto.setFrom(expectedFrom);
        String actualFrom = emailDto.getFrom();

        // Assert
        assertEquals(expectedFrom, actualFrom);
    }

    /**
     * Test setting and getting the 'subject' field.
     */
    @Test
    void setSubject_AndGetSubject_ReturnsCorrectValue() {
        // Arrange
        String expectedSubject = "Test Email Subject";

        // Act
        emailDto.setSubject(expectedSubject);
        String actualSubject = emailDto.getSubject();

        // Assert
        assertEquals(expectedSubject, actualSubject);
    }

    /**
     * Test setting and getting the 'body' field.
     */
    @Test
    void setBody_AndGetBody_ReturnsCorrectValue() {
        // Arrange
        String expectedBody = "This is the email body content.";

        // Act
        emailDto.setBody(expectedBody);
        String actualBody = emailDto.getBody();

        // Assert
        assertEquals(expectedBody, actualBody);
    }

    /**
     * Test that all fields are initially null.
     */
    @Test
    void newEmailDto_AllFieldsAreNull() {
        // Arrange
        EmailDto newDto = new EmailDto();

        // Assert
        assertNull(newDto.getTo());
        assertNull(newDto.getFrom());
        assertNull(newDto.getSubject());
        assertNull(newDto.getBody());
    }

    /**
     * Test setting fields to null.
     */
    @Test
    void setFieldsToNull_GettersReturnNull() {
        // Arrange
        emailDto.setTo("initial@email.com");
        emailDto.setFrom("initial@email.com");
        emailDto.setSubject("Initial Subject");
        emailDto.setBody("Initial Body");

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

    /**
     * Test setting fields to empty strings.
     */
    @Test
    void setFieldsToEmptyString_GettersReturnEmptyString() {
        // Arrange & Act
        emailDto.setTo("");
        emailDto.setFrom("");
        emailDto.setSubject("");
        emailDto.setBody("");

        // Assert
        assertEquals("", emailDto.getTo());
        assertEquals("", emailDto.getFrom());
        assertEquals("", emailDto.getSubject());
        assertEquals("", emailDto.getBody());
    }

    /**
     * Test with special characters in all fields.
     */
    @Test
    void setFieldsWithSpecialCharacters_GettersReturnCorrectValues() {
        // Arrange
        String specialTo = "user+tag@example.com";
        String specialFrom = "sender.name@sub.domain.com";
        String specialSubject = "Subject with émojis 🎉 & <special> chars";
        String specialBody = "Body with\nnewlines\tand\ttabs";

        // Act
        emailDto.setTo(specialTo);
        emailDto.setFrom(specialFrom);
        emailDto.setSubject(specialSubject);
        emailDto.setBody(specialBody);

        // Assert
        assertEquals(specialTo, emailDto.getTo());
        assertEquals(specialFrom, emailDto.getFrom());
        assertEquals(specialSubject, emailDto.getSubject());
        assertEquals(specialBody, emailDto.getBody());
    }

    /**
     * Test with very long strings.
     */
    @Test
    void setFieldsWithLongStrings_GettersReturnCorrectValues() {
        // Arrange
        String longTo = "a".repeat(1000) + "@example.com";
        String longFrom = "b".repeat(1000) + "@example.com";
        String longSubject = "c".repeat(5000);
        String longBody = "d".repeat(100000);

        // Act
        emailDto.setTo(longTo);
        emailDto.setFrom(longFrom);
        emailDto.setSubject(longSubject);
        emailDto.setBody(longBody);

        // Assert
        assertEquals(longTo, emailDto.getTo());
        assertEquals(longFrom, emailDto.getFrom());
        assertEquals(longSubject, emailDto.getSubject());
        assertEquals(longBody, emailDto.getBody());
    }

    /**
     * Test with unicode characters.
     */
    @Test
    void setFieldsWithUnicode_GettersReturnCorrectValues() {
        // Arrange
        String unicodeTo = "用户@example.com";
        String unicodeFrom = "发件人@example.com";
        String unicodeSubject = "日本語の件名";
        String unicodeBody = "Привет мир! 你好世界! مرحبا بالعالم";

        // Act
        emailDto.setTo(unicodeTo);
        emailDto.setFrom(unicodeFrom);
        emailDto.setSubject(unicodeSubject);
        emailDto.setBody(unicodeBody);

        // Assert
        assertEquals(unicodeTo, emailDto.getTo());
        assertEquals(unicodeFrom, emailDto.getFrom());
        assertEquals(unicodeSubject, emailDto.getSubject());
        assertEquals(unicodeBody, emailDto.getBody());
    }

    /**
     * Test setting all fields at once.
     */
    @Test
    void setAllFields_AllGettersReturnCorrectValues() {
        // Arrange
        String to = "recipient@test.com";
        String from = "sender@test.com";
        String subject = "Test Subject";
        String body = "Test Body";

        // Act
        emailDto.setTo(to);
        emailDto.setFrom(from);
        emailDto.setSubject(subject);
        emailDto.setBody(body);

        // Assert
        assertAll("All fields should be set correctly",
                () -> assertEquals(to, emailDto.getTo()),
                () -> assertEquals(from, emailDto.getFrom()),
                () -> assertEquals(subject, emailDto.getSubject()),
                () -> assertEquals(body, emailDto.getBody())
        );
    }

    /**
     * Test overwriting existing values.
     */
    @Test
    void overwriteExistingValues_GettersReturnNewValues() {
        // Arrange - set initial values
        emailDto.setTo("old@email.com");
        emailDto.setFrom("old@sender.com");
        emailDto.setSubject("Old Subject");
        emailDto.setBody("Old Body");

        // Act - overwrite with new values
        emailDto.setTo("new@email.com");
        emailDto.setFrom("new@sender.com");
        emailDto.setSubject("New Subject");
        emailDto.setBody("New Body");

        // Assert
        assertEquals("new@email.com", emailDto.getTo());
        assertEquals("new@sender.com", emailDto.getFrom());
        assertEquals("New Subject", emailDto.getSubject());
        assertEquals("New Body", emailDto.getBody());
    }

    /**
     * Test with whitespace-only strings.
     */
    @Test
    void setFieldsWithWhitespace_GettersReturnWhitespace() {
        // Arrange
        String whitespace = "   \t\n   ";

        // Act
        emailDto.setTo(whitespace);
        emailDto.setFrom(whitespace);
        emailDto.setSubject(whitespace);
        emailDto.setBody(whitespace);

        // Assert
        assertEquals(whitespace, emailDto.getTo());
        assertEquals(whitespace, emailDto.getFrom());
        assertEquals(whitespace, emailDto.getSubject());
        assertEquals(whitespace, emailDto.getBody());
    }

    /**
     * Test multiple recipients format.
     */
    @Test
    void setToWithMultipleRecipients_GettersReturnCorrectValue() {
        // Arrange
        String multipleRecipients = "user1@example.com, user2@example.com, user3@example.com";

        // Act
        emailDto.setTo(multipleRecipients);

        // Assert
        assertEquals(multipleRecipients, emailDto.getTo());
    }
}
