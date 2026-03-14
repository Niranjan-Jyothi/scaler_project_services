package org.example.userauthservice.clients;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaProducerClientTest {

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @InjectMocks
    private KafkaProducerClient kafkaProducerClient;

    @Test
    void sendMessage_WithValidTopicAndMessage_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "test-topic";
        String message = "Test message content";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(topic, message);
    }

    @Test
    void sendMessage_WithSignupTopic_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "signup";
        String message = "{\"to\":\"user@example.com\",\"subject\":\"Welcome\"}";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send("signup", message);
    }

    @Test
    void sendMessage_WithEmptyMessage_ShouldStillCallKafkaTemplate() {
        // Arrange
        String topic = "test-topic";
        String message = "";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(topic, message);
    }

    @Test
    void sendMessage_WithNullMessage_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "test-topic";
        String message = null;

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(topic, null);
    }

    @Test
    void sendMessage_WithNullTopic_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = null;
        String message = "Test message";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(null, message);
    }

    @Test
    void sendMessage_WithJsonMessage_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "signup";
        String jsonMessage = "{\"to\":\"john@example.com\",\"from\":\"noreply@ecommerce-platform.com\",\"subject\":\"Welcome to E-Commerce Platform\",\"body\":\"Have a good learning experience\"}";

        // Act
        kafkaProducerClient.sendMessage(topic, jsonMessage);

        // Assert
        verify(kafkaTemplate).send(topic, jsonMessage);
    }

    @Test
    void sendMessage_ShouldCallKafkaTemplateExactlyOnce() {
        // Arrange
        String topic = "single-call-topic";
        String message = "Single message";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate, times(1)).send(topic, message);
    }

    @Test
    void sendMessage_WithMultipleCalls_ShouldCallKafkaTemplateMultipleTimes() {
        // Arrange
        String topic1 = "topic1";
        String message1 = "message1";
        String topic2 = "topic2";
        String message2 = "message2";

        // Act
        kafkaProducerClient.sendMessage(topic1, message1);
        kafkaProducerClient.sendMessage(topic2, message2);

        // Assert
        verify(kafkaTemplate).send(topic1, message1);
        verify(kafkaTemplate).send(topic2, message2);
        verify(kafkaTemplate, times(2)).send(anyString(), anyString());
    }

    @Test
    void sendMessage_WithLongMessage_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "long-message-topic";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("Long message content ");
        }
        String longMessage = sb.toString();

        // Act
        kafkaProducerClient.sendMessage(topic, longMessage);

        // Assert
        verify(kafkaTemplate).send(topic, longMessage);
    }

    @Test
    void sendMessage_WithSpecialCharacters_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "special-chars-topic";
        String message = "Special chars: @#$%^&*()_+-={}[]|\\:\";<>?,./~`";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(topic, message);
    }

    @Test
    void sendMessage_WithUnicodeCharacters_ShouldCallKafkaTemplate() {
        // Arrange
        String topic = "unicode-topic";
        String message = "Unicode: 你好世界 مرحبا العالم שלום עולם";

        // Act
        kafkaProducerClient.sendMessage(topic, message);

        // Assert
        verify(kafkaTemplate).send(topic, message);
    }
}
