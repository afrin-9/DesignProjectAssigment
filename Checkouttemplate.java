abstract class CheckoutTemplate {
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



class POSCheckout extends CheckoutTemplate {

    private final PaymentStrategy paymentStrategy;

    POSCheckout(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    @Override
    protected boolean processPayment(double amount) {
        System.out.println("[Template] Processing via: " + paymentStrategy.methodName());
        return paymentStrategy.pay(amount);
    }
}