package Strategy;

public class Main {
    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();
        int amount = 1500;
        CardPayment cardPayment = new CardPayment();
        CashPayment cashPayment = new CashPayment();
        store.setPaymentStrategy(cardPayment);
        store.doPayment(amount);

        store.setPaymentStrategy(cashPayment);
        store.doPayment(amount);
    }

}
