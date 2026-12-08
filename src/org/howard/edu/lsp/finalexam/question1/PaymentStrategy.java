package org.howard.edu.lsp.finalexam.question1;

/**
 * Defines a common interface for different
 * payment-processing strategies.
 */
public interface PaymentStrategy {

    /**
     * Processes a payment using the selected strategy.
     *
     * @param amount the payment amount
     * @return the formatted payment message
     */
    String processPayment(double amount);
}