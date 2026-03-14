package org.example.emailservice.consumers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.emailservice.dtos.EmailDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaConsumerClientTest {

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private KafkaConsumerClient kafkaConsumerClient;

    @BeforeEach
    void setUp() throws Exception {
        Field f = KafkaConsumerClient.class.getDeclaredField("emailPassword");
        f.setAccessible(true);
        f.set(kafkaConsumerClient, "testPassword");
    }

    @Test
    void sendEmail_JsonProcessingException_ThrowsRuntimeException() throws Exception {
        String badJson = "not-json";
        JsonProcessingException cause = mock(JsonProcessingException.class);
        when(objectMapper.readValue(eq(badJson), eq(EmailDto.class))).thenThrow(cause);

        // KafkaConsumerClient wraps JsonProcessingException in RuntimeException
        Exception thrown = assertThrows(Exception.class, () -> kafkaConsumerClient.sendEmail(badJson));
        assertNotNull(thrown);
        verify(objectMapper).readValue(eq(badJson), eq(EmailDto.class));
    }

    @Test
    void sendEmail_ObjectMapperInvokedWithCorrectType() throws Exception {
        String json = "{\"to\":\"a@b.com\",\"from\":\"c@d.com\",\"subject\":\"Hi\",\"body\":\"Body\"}";
        EmailDto dto = new EmailDto();
        dto.setTo("a@b.com");
        dto.setFrom("c@d.com");
        dto.setSubject("Hi");
        dto.setBody("Body");

        // After parsing, SMTP session is created — it will fail at Transport.send which
        // EmailUtil catches internally. So the method should not propagate any exception.
        when(objectMapper.readValue(eq(json), eq(EmailDto.class))).thenReturn(dto);

        // Should not throw — EmailUtil.sendEmail catches all mail exceptions internally
        assertDoesNotThrow(() -> kafkaConsumerClient.sendEmail(json));
        verify(objectMapper, times(1)).readValue(eq(json), eq(EmailDto.class));
    }
}
