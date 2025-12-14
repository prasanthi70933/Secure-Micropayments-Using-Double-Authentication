
package payment;

public class PaymentProcessor {
    public static boolean process(double amount) {
        return amount > 0 && amount <= 10000;
    }
}
