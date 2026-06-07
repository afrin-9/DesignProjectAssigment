// ─────────────────────────────────────────────────────────────
// FILE 5: ZuPOSPayment.java
// Purpose: Entry point — demonstrates all four patterns working
//          together in three real-world POS scenarios:
//
//   Scenario A — CARD + fraud check  →  normal amount ($250)
//   Scenario B — CARD + fraud check  →  blocked amount ($15,000)
//   Scenario C — QR, no fraud check  →  kiosk low-risk ($99)
//   Scenario D — CASH, no fraud check → cash counter ($430)
// ─────────────────────────────────────────────────────────────

public class ZuPOSPayment {

    public static void main(String[] args) {

        // ── Scenario A: Card payment, fraud check ON, normal amount ──
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO A — Card | Fraud Check ON | $250");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cardProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CARD,
            true  // fraud check enabled
        );
        CheckoutTemplate checkout = new POSCheckout(cardProcessor);
        checkout.checkout(250.00);


        // ── Scenario B: Card payment, fraud check ON, large amount (blocked) ──
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO B — Card | Fraud Check ON | $15,000 (should block)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cardProcessorHighRisk = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CARD,
            true  // fraud check enabled — will block this
        );
        checkout = new POSCheckout(cardProcessorHighRisk);
        checkout.checkout(15_000.00);


        // ── Scenario C: QR payment, fraud check OFF (low-risk kiosk) ──
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO C — QR | Fraud Check OFF | $99 (kiosk)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy qrProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.QR,
            false  // no fraud check for kiosk
        );
        checkout = new POSCheckout(qrProcessor);
        checkout.checkout(99.00);


        // ── Scenario D: Cash payment, no fraud check (cash counter) ──
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO D — Cash | Fraud Check OFF | $430");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cashProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CASH,
            false  // cash needs no fraud check
        );
        checkout = new POSCheckout(cashProcessor);
        checkout.checkout(430.00);
    }
}