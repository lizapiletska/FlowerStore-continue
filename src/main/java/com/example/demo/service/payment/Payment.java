package com.example.demo.service.payment;

/**
 * Strategy interface for all payment methods.
 */
public interface Payment {
    /**
     * Executes the payment process for a given price.
     * @param price The total price to be paid.
     */
    void pay(double price);
}
