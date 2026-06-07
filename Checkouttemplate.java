// ─────────────────────────────────────────────────────────────
// FILE 4: CheckoutTemplate.java
// Pattern: TEMPLATE METHOD
// Purpose: Defines a fixed checkout sequence that every POS
//          transaction must follow. Subclasses implement only
//          the payment step — the sequence itself never changes.
//
// Fixed sequence:
//   1. validateOrder
//   2. processPayment   ← abstract, subclass fills this in
//   3. printReceipt     (only on success)
//   4. notifyCustomer   (only on success)
//   5. handleFailure    (only on failure)
// ─────────────────────────────────────────────────────────────

abstract class CheckoutTemplate {

    // Template method — sealed with 'final' so no subclass
    // can reorder or skip steps in the checkout flow
    public final void checkout(double amount) {
        System.out.println("\n=== Checkout Started ===");
        validateOrder(amount);
        boolean success = processPayment(amount);
        if (success) {
            printReceipt(amount);
            notifyCustomer();
        } else {
            handleFailure();
        }
        System.out.println("=== Checkout Complete ===\n");
    }

    // Default step — can be overridden but has sensible default
    protected void validateOrder(double amount) {
        System.out.println("[Template] Validating order: $" + amount);
    }

    // Abstract step — subclass MUST provide the payment logic
    protected abstract boolean processPayment(double amount);

    // Default step — can be overridden if receipt format differs
    protected void printReceipt(double amount) {
        System.out.println("[Template] Printing receipt for $" + amount);
    }

    // Default step — can be overridden for different notification channels
    protected void notifyCustomer() {
        System.out.println("[Template] Sending confirmation to customer.");
    }

    // Default step — handles payment failure
    protected void handleFailure() {
        System.out.println("[Template] Payment failed. Please retry or choose another method.");
    }
}


// ─────────────────────────────────────────────────────────────
// Concrete checkout — plugs a Strategy into the Template
// ─────────────────────────────────────────────────────────────

class POSCheckout extends CheckoutTemplate {

    private final PaymentStrategy paymentStrategy;

    POSCheckout(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    @Override
    protected boolean processPayment(double amount) {
        System.out.println("[Template] Processing via: " + paymentStrategy.methodName());
        // This single call triggers the entire decorator chain:
        // AuditLog → FraudCheck (optional) → concrete Strategy
        return paymentStrategy.pay(amount);
    }
}