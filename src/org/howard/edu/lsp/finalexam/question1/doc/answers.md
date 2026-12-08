# Question 1 — Object-Oriented Design and Refactoring

## Part C — Design Explanation and Justification

### A. Pattern Identification

The design pattern used in my refactored implementation is the Strategy design pattern. This pattern allows different behaviors to be encapsulated in separate classes and used interchangeably at runtime.

In my implementation, PaymentStrategy is the common interface that defines the processPayment(double amount) method. CreditCardPayment, PayPalPayment, and BankTransferPayment are concrete strategies that implement this interface. PaymentProcessor acts as the context and delegates payment processing to the currently selected strategy.

The setPaymentType() method allows the client to change payment strategies at runtime without creating a new PaymentProcessor instance.

### B. Design Justification

I selected the Strategy design pattern because the original implementation relied on multiple conditional statements to determine which payment method to use. As additional payment methods are introduced, these conditional statements would become increasingly difficult to maintain.

My refactored implementation separates each payment behavior into its own class. This improves maintainability, encapsulation, and separation of responsibilities.

The PaymentProcessor class uses a HashMap to store supported payment strategies. Instead of checking multiple payment types inside processPayment(), it delegates the operation to the selected PaymentStrategy object.

This design also supports the Open-Closed Principle because additional payment strategies can be introduced without modifying existing strategy classes or the processPayment() method.

## Part D — Requirements Evolution

If Howard University introduces Apple Pay and Google Pay, the following changes would be necessary:

1. Create an ApplePayPayment class that implements the PaymentStrategy interface and provides its own processPayment() implementation.

2. Create a GooglePayPayment class that implements the PaymentStrategy interface and provides its own processPayment() implementation.

3. Modify the PaymentProcessor constructor to register both new strategies in the existing HashMap using the keys APPLEPAY and GOOGLEPAY.

The PaymentStrategy interface, existing payment strategy classes, setPaymentType() method, and processPayment() method would remain unchanged.

Additional JUnit tests could also be introduced to verify the new payment messages and runtime switching between the new and existing payment methods.

This demonstrates the extensibility of the Strategy design pattern because new payment behaviors can be introduced with minimal changes to the existing application.