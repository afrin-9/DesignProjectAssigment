// ─────────────────────────────────────────────────────────────
// FILE 2: PaymentDecorator.java
// Pattern: DECORATOR
// Purpose: Wraps a PaymentStrategy to add cross-cutting
//          concerns — fraud detection and audit logging —
//          without modifying the original strategy classes.
// ─────────────────────────────────────────────────────────────

abstract class PaymentDecorator implements PaymentStrategy {
    protected final PaymentStrategy wrapped;

    PaymentDecorator(PaymentStrategy wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String methodName() {
        return wrapped.methodName();
    }
}

class FraudCheckDecorator extends PaymentDecorator {

    FraudCheckDecorator(PaymentStrategy wrapped) {
        super(wrapped);
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("  [FraudCheck] Running fraud detection for $" + amount + "...");
        if (amount > 10_000) {
            System.out.println("  [FraudCheck] BLOCKED — amount exceeds limit!");
            return false;
        }
        return wrapped.pay(amount);
    }
}

class AuditLogDecorator extends PaymentDecorator {

    AuditLogDecorator(PaymentStrategy wrapped) {
        super(wrapped);
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("  [AuditLog] Logging transaction: " + methodName() + " $" + amount);
        boolean result = wrapped.pay(amount);
        System.out.println("  [AuditLog] Transaction result: " + (result ? "SUCCESS" : "FAILED"));
        return result;
    }
}