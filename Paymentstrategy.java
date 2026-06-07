// ─────────────────────────────────────────────────────────────
// FILE 1: PaymentStrategy.java
// Pattern: STRATEGY
// Purpose: Defines the payment algorithm interface and all
//          concrete payment methods (Cash, Card, QR)
// ─────────────────────────────────────────────────────────────

interface PaymentStrategy {
    boolean pay(double amount);
    String methodName();
}

class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [Cash] Accepted: $" + amount);
        return true;
    }

    @Override
    public String methodName() { return "CASH"; }
}

class CardPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [Card] Charging $" + amount + " to card terminal...");
        return true;
    }

    @Override
    public String methodName() { return "CARD"; }
}

class QRPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("  [QR] Scanning QR, transferring $" + amount + "...");
        return true;
    }

    @Override
    public String methodName() { return "QR"; }
}