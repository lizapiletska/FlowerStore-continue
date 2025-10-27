package com.example.demo.service.payment;

import org.springframework.stereotype.Component;
import java.util.Locale;

/**
 * Concrete strategy for processing payments using a Credit Card.
 */
@Component
public final class CreditCardPaymentStrategy implements Payment {

    /**
     * Executes the credit card payment simulation.
     *
     * @param price The price to be paid.
     */
    @Override
    public void pay(final double price) {

        final String successMessage =
                "Payment successful: Processed $%.2f using Credit Card"
                        + " (Secure transaction simulated).%n";

        System.out.printf(Locale.US, successMessage, price);
    }
}
