package com.example.demo;



import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public boolean validatePaymentDetails(String payer, double amount) {
        return payer != null && !payer.trim().isEmpty()
                && amount > 0;
    }

    public String processPayment(String payer, double amount) {
        if (!validatePaymentDetails(payer, amount)) {
            return "Payment Failed";
        }

        return "Payment Successful";
    }
}
