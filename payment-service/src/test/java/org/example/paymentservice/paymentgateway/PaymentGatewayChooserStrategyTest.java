package org.example.paymentservice.paymentgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PaymentGatewayChooserStrategyTest {

    @Mock
    private RazorpayPaymentGateway razorpayPaymentGateway;

    @Mock
    private StripePaymentGateway stripePaymentGateway;

    @InjectMocks
    private PaymentGatewayChooserStrategy paymentGatewayChooserStrategy;

    @Test
    void getBestPaymentGateway_ReturnsStripePaymentGateway() {
        // Act
        IPaymentGateway result = paymentGatewayChooserStrategy.getBestPaymentGateway();

        // Assert
        assertNotNull(result);
        assertSame(stripePaymentGateway, result);
        assertTrue(result instanceof StripePaymentGateway);
    }

    @Test
    void getBestPaymentGateway_AlwaysReturnsStripe_NotRazorpay() {
        // Act
        IPaymentGateway result = paymentGatewayChooserStrategy.getBestPaymentGateway();

        // Assert
        assertNotSame(razorpayPaymentGateway, result);
    }

    @Test
    void getBestPaymentGateway_CalledMultipleTimes_ReturnsSameGateway() {
        // Act
        IPaymentGateway firstCall = paymentGatewayChooserStrategy.getBestPaymentGateway();
        IPaymentGateway secondCall = paymentGatewayChooserStrategy.getBestPaymentGateway();
        IPaymentGateway thirdCall = paymentGatewayChooserStrategy.getBestPaymentGateway();

        // Assert
        assertSame(firstCall, secondCall);
        assertSame(secondCall, thirdCall);
    }

    @Test
    void getBestPaymentGateway_ReturnsIPaymentGatewayImplementation() {
        // Act
        IPaymentGateway result = paymentGatewayChooserStrategy.getBestPaymentGateway();

        // Assert
        assertTrue(result instanceof IPaymentGateway);
    }
}
