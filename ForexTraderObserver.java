package Prac6;

public class ForexTraderObserver implements IObserver {

    @Override
    public void update(String currency, double rate) {
        if (rate > 500) {
            System.out.println("Forex Trader: SELL " + currency + "!");
        } else {
            System.out.println("Forex Trader: BUY " + currency + "!");
        }
    }
}
