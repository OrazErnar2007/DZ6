package Prac6;

public class Main {
    public static void main(String[] args) {

        CurrencyExchange exchange = new CurrencyExchange();

        IObserver bankApp = new BankAppObserver("Halyk Bank");
        IObserver mobileApp = new MobileAppObserver();
        IObserver trader = new ForexTraderObserver();

        exchange.attach(bankApp);
        exchange.attach(mobileApp);
        exchange.attach(trader);

        exchange.setRate("USD", 495.5);
        exchange.setRate("EUR", 520.3);

        exchange.detach(mobileApp);

        exchange.setRate("USD", 505.0);
    }
}
