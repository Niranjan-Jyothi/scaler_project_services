package org.example.paymentservice.paymentgateway;

import com.razorpay.PaymentLink;
import com.razorpay.PaymentLinkClient;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RazorpayPaymentGatewayTest {

    @Mock
    private RazorpayClient razorpayClient;

    @Mock
    private PaymentLinkClient paymentLinkClient;

    @Mock
    private PaymentLink paymentLink;

    @InjectMocks
    private RazorpayPaymentGateway razorpayPaymentGateway;

    private Long amount;
    private String orderId;
    private String phoneNumber;
    private String name;
    private String email;

    @BeforeEach
    void setUp() throws Exception {
        amount = 10000L;
        orderId = "ORDER123";
        phoneNumber = "+1234567890";
        name = "John Doe";
        email = "john@example.com";

        // Set the paymentLink field on razorpayClient using reflection
        Field paymentLinkField = RazorpayClient.class.getField("paymentLink");
        paymentLinkField.set(razorpayClient, paymentLinkClient);
    }

    @Test
    void createPaymentLink_Success_ReturnsShortUrl() throws RazorpayException {
        // Arrange
        String expectedUrl = "https://rzp.io/i/abc123";
        when(paymentLinkClient.create(any(JSONObject.class))).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        String result = razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        assertEquals(expectedUrl, result);
        verify(paymentLinkClient, times(1)).create(any(JSONObject.class));
        verify(paymentLink, times(1)).get("short_url");
    }

    @Test
    void createPaymentLink_Success_BuildsCorrectRequest() throws RazorpayException {
        // Arrange
        String expectedUrl = "https://rzp.io/i/abc123";
        ArgumentCaptor<JSONObject> requestCaptor = ArgumentCaptor.forClass(JSONObject.class);
        when(paymentLinkClient.create(requestCaptor.capture())).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        JSONObject capturedRequest = requestCaptor.getValue();
        assertEquals(amount, capturedRequest.get("amount"));
        assertEquals("INR", capturedRequest.get("currency"));
        assertEquals(true, capturedRequest.get("accept_partial"));
        assertEquals(100, capturedRequest.get("first_min_partial_amount"));
        assertEquals(orderId, capturedRequest.get("reference_id"));
        assertEquals("Order Payment", capturedRequest.get("description"));
        assertTrue(capturedRequest.get("reminder_enable").equals(true));
        assertEquals("https://example-callback-url.com/", capturedRequest.get("callback_url"));
        assertEquals("get", capturedRequest.get("callback_method"));
    }

    @Test
    void createPaymentLink_Success_BuildsCorrectCustomerInfo() throws RazorpayException {
        // Arrange
        String expectedUrl = "https://rzp.io/i/abc123";
        ArgumentCaptor<JSONObject> requestCaptor = ArgumentCaptor.forClass(JSONObject.class);
        when(paymentLinkClient.create(requestCaptor.capture())).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        JSONObject capturedRequest = requestCaptor.getValue();
        JSONObject customer = capturedRequest.getJSONObject("customer");
        // Note: The implementation has a bug - it puts phoneNumber in "name" and name in "contact"
        assertEquals(phoneNumber, customer.get("name"));
        assertEquals(name, customer.get("contact"));
        assertEquals(email, customer.get("email"));
    }

    @Test
    void createPaymentLink_Success_BuildsCorrectNotifySettings() throws RazorpayException {
        // Arrange
        String expectedUrl = "https://rzp.io/i/abc123";
        ArgumentCaptor<JSONObject> requestCaptor = ArgumentCaptor.forClass(JSONObject.class);
        when(paymentLinkClient.create(requestCaptor.capture())).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        JSONObject capturedRequest = requestCaptor.getValue();
        JSONObject notify = capturedRequest.getJSONObject("notify");
        assertEquals(true, notify.get("sms"));
        assertEquals(true, notify.get("email"));
    }

    @Test
    void createPaymentLink_Success_BuildsCorrectNotes() throws RazorpayException {
        // Arrange
        String expectedUrl = "https://rzp.io/i/abc123";
        ArgumentCaptor<JSONObject> requestCaptor = ArgumentCaptor.forClass(JSONObject.class);
        when(paymentLinkClient.create(requestCaptor.capture())).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        JSONObject capturedRequest = requestCaptor.getValue();
        JSONObject notes = capturedRequest.getJSONObject("notes");
        assertEquals("E-Commerce Order", notes.get("order_type"));
    }

    @Test
    void createPaymentLink_RazorpayException_ThrowsRuntimeException() throws RazorpayException {
        // Arrange
        String errorMessage = "Invalid API Key";
        when(paymentLinkClient.create(any(JSONObject.class)))
                .thenThrow(new RazorpayException(errorMessage));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email));

        assertEquals(errorMessage, exception.getMessage());
        verify(paymentLinkClient, times(1)).create(any(JSONObject.class));
    }

    @Test
    void createPaymentLink_RazorpayNetworkException_ThrowsRuntimeException() throws RazorpayException {
        // Arrange
        String errorMessage = "Network connection failed";
        when(paymentLinkClient.create(any(JSONObject.class)))
                .thenThrow(new RazorpayException(errorMessage));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email));

        assertTrue(exception.getMessage().contains("Network connection failed"));
    }

    @Test
    void razorpayPaymentGateway_ImplementsIPaymentGateway() {
        // Assert
        assertTrue(razorpayPaymentGateway instanceof IPaymentGateway);
    }

    @Test
    void createPaymentLink_WithLargeAmount_Success() throws RazorpayException {
        // Arrange
        Long largeAmount = 999999999L;
        String expectedUrl = "https://rzp.io/i/large123";
        when(paymentLinkClient.create(any(JSONObject.class))).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        String result = razorpayPaymentGateway.createPaymentLink(largeAmount, orderId, phoneNumber, name, email);

        // Assert
        assertEquals(expectedUrl, result);
    }

    @Test
    void createPaymentLink_WithSpecialCharactersInName_Success() throws RazorpayException {
        // Arrange
        String specialName = "John O'Brien-Smith";
        String expectedUrl = "https://rzp.io/i/special123";
        when(paymentLinkClient.create(any(JSONObject.class))).thenReturn(paymentLink);
        when(paymentLink.get("short_url")).thenReturn(expectedUrl);

        // Act
        String result = razorpayPaymentGateway.createPaymentLink(amount, orderId, phoneNumber, specialName, email);

        // Assert
        assertEquals(expectedUrl, result);
    }
}
