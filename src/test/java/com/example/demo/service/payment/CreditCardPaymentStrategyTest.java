package com.example.demo.service.payment;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreditCardPaymentStrategyTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private CreditCardPaymentStrategy strategy;
    private static final double TEST_PRICE = 99.99;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        strategy = new CreditCardPaymentStrategy();
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testPayPrintsCreditCardSuccessMessage() {
        strategy.pay(TEST_PRICE);

        String output = outContent.toString();
        assertTrue(output.contains("Credit Card"),
                "Output should confirm payment via Credit Card.");
        assertTrue(output.contains(String.format(Locale.US, "%.2f", TEST_PRICE)),
                "Output should show the correct price was processed.");
        assertTrue(output.contains("Payment successful"),
                "Output should indicate success.");
    }

    @Test
    void testPayHandlesZeroPrice() {
        strategy.pay(0.0);

        String output = outContent.toString();
        assertTrue(output.contains("0.00"),
                "Output should handle a zero price payment.");
        assertTrue(output.contains("Credit Card"),
                "Output should confirm payment via Credit Card even for $0.");
    }
}