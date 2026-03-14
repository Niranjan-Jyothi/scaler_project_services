package org.example.paymentservice.paymentgateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.json.JSONObject;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.PaymentLink;

@Component
public class RazorpayPaymentGateway implements IPaymentGateway {

    private static final Logger logger = LoggerFactory.getLogger(RazorpayPaymentGateway.class);

    @Autowired
    private RazorpayClient razorpayClient;

    public String createPaymentLink(Long amount,String orderId,String phoneNumber,String name, String email) {
        try {
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amount);
            paymentLinkRequest.put("currency", "INR");
            paymentLinkRequest.put("accept_partial", true);
            paymentLinkRequest.put("first_min_partial_amount", 100);
            paymentLinkRequest.put("expire_by", 1768672196);
            paymentLinkRequest.put("reference_id", orderId);
            paymentLinkRequest.put("description", "Order Payment");
            JSONObject customer = new JSONObject();
            customer.put("name", phoneNumber);
            customer.put("contact", name);
            customer.put("email", email);
            paymentLinkRequest.put("customer", customer);
            JSONObject notify = new JSONObject();
            notify.put("sms", true);
            notify.put("email", true);
            paymentLinkRequest.put("notify", notify);
            paymentLinkRequest.put("reminder_enable", true);
            JSONObject notes = new JSONObject();
            notes.put("order_type", "E-Commerce Order");
            paymentLinkRequest.put("notes", notes);
            paymentLinkRequest.put("callback_url", "https://example-callback-url.com/");
            paymentLinkRequest.put("callback_method", "get");

            PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);
            return payment.get("short_url");
        }catch (RazorpayException exception) {
            logger.error("Failed to create Razorpay payment link: {}", exception.getMessage());
            throw new RuntimeException(exception.getMessage());
        }
    }
}
