package com.example.demo.service.payment;

import org.springframework.stereotype.Component;
import java.util.Locale;

/**
 * Concrete strategy for processing payments using PayPal.
 */
@Component
public final class PayPalPaymentStrategy implements Payment {

    /**
     * Executes the PayPal payment simulation.
     *
     * @param price The final price to be paid.
     */
    @Override
    public void pay(final double price) {

        final String successMessage =
                "Payment successful: Redirected to PayPal for $%.2f"
                        + " authorization (Simulated).%n";
        System.out.printf(Locale.US, successMessage, price);
    }
}
