public class Zupospayment {

    public static void main(String[] args) {

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO A — Card | Fraud Check ON | $250");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cardProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CARD,
            true  
        );
        CheckoutTemplate checkout = new POSCheckout(cardProcessor);
        checkout.checkout(250.00);


        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO B — Card | Fraud Check ON | $15,000 (should block)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cardProcessorHighRisk = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CARD,
            true  
        );
        checkout = new POSCheckout(cardProcessorHighRisk);
        checkout.checkout(15_000.00);


        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO C — QR | Fraud Check OFF | $99 (kiosk)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy qrProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.QR,
            false  
        );
        checkout = new POSCheckout(qrProcessor);
        checkout.checkout(99.00);


        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("SCENARIO D — Cash | Fraud Check OFF | $430");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        PaymentStrategy cashProcessor = PaymentProcessorFactory.create(
            PaymentProcessorFactory.PaymentType.CASH,
            false  
        );
        checkout = new POSCheckout(cashProcessor);
        checkout.checkout(430.00);
    }
}