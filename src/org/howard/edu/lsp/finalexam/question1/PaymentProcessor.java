package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

/**
 * Processes payments using interchangeable payment
 * strategies that can be selected at runtime.
 */
public class PaymentProcessor {

    private PaymentStrategy strategy;

    private final Map<String, PaymentStrategy> strategies =
            new HashMap<>();

    /**
     * Constructs a payment processor and registers
     * the supported payment strategies.
     */
    public PaymentProcessor() {
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects a payment strategy using a case-insensitive
     * payment type name.
     *
     * @param paymentType the requested payment type
     * @throws IllegalArgumentException if the type is unsupported
     */
    public void setPaymentType(String paymentType) {
        PaymentStrategy selected = paymentType == null
                ? null
                : strategies.get(paymentType.toUpperCase(Locale.ROOT));

        if (selected == null) {
            throw new IllegalArgumentException(
                    "Unsupported payment type");
        }

        strategy = selected;
    }

    /**
     * Processes a payment using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the formatted payment message
     * @throws IllegalStateException if no strategy is selected
     */
    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException(
                    "No payment type selected");
        }

        return strategy.processPayment(amount);
    }
}
