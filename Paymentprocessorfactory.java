// ─────────────────────────────────────────────────────────────
// FILE 3: PaymentProcessorFactory.java
// Pattern: FACTORY METHOD
// Purpose: Centralizes the creation and decoration of payment
//          processors. Callers request a type — the factory
//          builds the correct strategy and wraps it with the
//          appropriate decorators automatically.
// ─────────────────────────────────────────────────────────────

class PaymentProcessorFactory {

    enum PaymentType {
        CASH,
        CARD,
        QR
    }

    /**
     * Factory method — creates the correct PaymentStrategy
     * and applies standard decorators based on configuration.
     *
     * @param type             The payment method to create
     * @param enableFraudCheck Whether to apply fraud detection
     * @return A fully decorated PaymentStrategy ready for use
     */
    public static PaymentStrategy create(PaymentType type, boolean enableFraudCheck) {

        // Step 1: Create the concrete strategy (core algorithm)
        PaymentStrategy processor = switch (type) {
            case CASH -> new CashPayment();
            case CARD -> new CardPayment();
            case QR   -> new QRPayment();
        };

        // Step 2: Conditionally wrap with fraud check decorator
        if (enableFraudCheck) {
            processor = new FraudCheckDecorator(processor);
        }

        // Step 3: Always wrap with audit log decorator (outermost layer)
        processor = new AuditLogDecorator(processor);

        return processor;
    }
}