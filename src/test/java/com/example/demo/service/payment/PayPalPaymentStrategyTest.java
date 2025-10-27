package com.example.demo.service.payment;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PayPalPaymentStrategyTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private PayPalPaymentStrategy strategy;
    private static final double TEST_PRICE = 150.75;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        strategy = new PayPalPaymentStrategy();
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testPayPrintsPayPalRedirectMessage() {
        strategy.pay(TEST_PRICE);

        String output = outContent.toString();
        assertTrue(output.contains("PayPal"),
                "Output should confirm payment via PayPal.");
        assertTrue(output.contains(String.format(Locale.US, "%.2f", TEST_PRICE)),
                "Output should show the correct price for authorization.");
        assertTrue(output.contains("Redirected to PayPal"),
                "Output should indicate the PayPal flow.");
    }

    @Test
    void testPayHandlesLargePrice() {
        double largePrice = 12345.67;
        strategy.pay(largePrice);

        String output = outContent.toString();
        assertTrue(output.contains(String.format(Locale.US, "%.2f", largePrice)),
                "Output should correctly format and display the large price.");
        assertTrue(output.contains("authorization"),
                "Output should still indicate authorization flow.");
    }
}