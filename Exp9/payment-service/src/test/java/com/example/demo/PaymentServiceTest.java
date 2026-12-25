package com.example.demo;



import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class PaymentServiceTest {

    private final PaymentService paymentService = new PaymentService();

    @Test
    void testValidPayment() {
        String result = paymentService.processPayment("Pavani", 500);
        assertThat(result).isEqualTo("Payment Successful");
    }

    @Test
    void testInvalidAmount() {
        String result = paymentService.processPayment("Pavani", -100);
        assertThat(result).isEqualTo("Payment Failed");
    }

    @Test
    void testMissingDetails() {
        String result = paymentService.processPayment(null, 500);
        assertThat(result).isEqualTo("Payment Failed");
    }
}
