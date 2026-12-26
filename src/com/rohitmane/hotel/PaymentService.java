package com.rohitmane.hotel;

/**
 * Simulates payment processing for hotel reservations.
 */
public class PaymentService {
    public boolean processPayment(String method, double amount) {
        if (amount <= 0) {
            return false;
        }
        System.out.printf("Processing payment of $%.2f via %s...%n", amount, method);
        System.out.println("Payment successful!");
        return true;
    }
}
