class PaymentProcessorFactory {

    enum PaymentType {
        CASH,
        CARD,
        QR
    }

    public static PaymentStrategy create(PaymentType type, boolean enableFraudCheck) {

        // Step 1: Create the concrete strategy 
        PaymentStrategy processor = switch (type) {
            case CASH -> new CashPayment();
            case CARD -> new CardPayment();
            case QR   -> new QRPayment();
        };

        // Step 2: Conditionally wrap with fraud check decorator
        if (enableFraudCheck) {
            processor = new FraudCheckDecorator(processor);
        }

        // Step 3: Always wrap with audit log decorator 
        processor = new AuditLogDecorator(processor);

        return processor;
    }
}