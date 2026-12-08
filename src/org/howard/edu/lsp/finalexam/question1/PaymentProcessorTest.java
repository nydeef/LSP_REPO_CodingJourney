package org.howard.edu.lsp.finalexam.question1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests payment-processing strategies, runtime switching,
 * and exception handling.
 */
public class PaymentProcessorTest {

    private PaymentProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PaymentProcessor();
    }

    /**
     * Verifies that a Credit Card payment of $100.0
     * returns the expected payment message.
     */
    @Test
    void testCreditCardPayment() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0",
                processor.processPayment(100.0));
    }

    /**
     * Verifies that a PayPal payment of $50.5
     * returns the expected payment message.
     */
    @Test
    void testPayPalPayment() {
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $50.5",
                processor.processPayment(50.5));
    }

    /**
     * Verifies that a Bank Transfer payment of $250.0
     * returns the expected payment message.
     */
    @Test
    void testBankTransferPayment() {
        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $250.0",
                processor.processPayment(250.0));
    }

    /**
     * Verifies that the same PaymentProcessor instance
     * can switch between all three payment types.
     */
    @Test
    void testSwitchingPaymentTypes() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0",
                processor.processPayment(100.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $100.0",
                processor.processPayment(100.0));

        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $100.0",
                processor.processPayment(100.0));
    }

    /**
     * Verifies that a previously selected payment type
     * can be selected again.
     */
    @Test
    void testSwitchBackToOriginalPaymentType() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0",
                processor.processPayment(200.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $200.0",
                processor.processPayment(200.0));

        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0",
                processor.processPayment(200.0));
    }

    /**
     * Verifies that zero and negative payment amounts
     * preserve the original behavior.
     */
    @Test
    void testZeroAndNegativeAmounts() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $0.0",
                processor.processPayment(0.0));

        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $-10.0",
                processor.processPayment(-10.0));
    }

    /**
     * Verifies that payment type names are
     * case-insensitive.
     */
    @Test
    void testCaseInsensitivePaymentType() {
        processor.setPaymentType("credit");
        assertEquals("Credit Card payment: $100.0",
                processor.processPayment(100.0));
    }

    /**
     * Verifies that an unsupported payment type throws
     * an IllegalArgumentException with the required message.
     */
    @Test
    void testUnsupportedPaymentType() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> processor.setPaymentType("CASH")
        );

        assertEquals("Unsupported payment type",
                exception.getMessage());
    }

    /**
     * Verifies that processing a payment without selecting
     * a payment type throws an IllegalStateException.
     */
    @Test
    void testPaymentWithoutSelectingType() {
        assertThrows(
                IllegalStateException.class,
                () -> processor.processPayment(100.0)
        );
    }
}