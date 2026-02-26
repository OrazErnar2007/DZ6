package Prac6;

import java.util.*;

public class CurrencyExchange implements ISubject {

    private List<IObserver> observers = new ArrayList<>();
    private Map<String, Double> rates = new HashMap<>();

    @Override
    public void attach(IObserver observer) {
        observers.add(observer);
        System.out.println("Observer added.");
    }

    @Override
    public void detach(IObserver observer) {
        observers.remove(observer);
        System.out.println("Observer removed.");
    }

    @Override
    public void notifyObservers(String currency, double rate) {
        for (IObserver observer : observers) {
            observer.update(currency, rate);
        }
    }

    public void setRate(String currency, double rate) {
        rates.put(currency, rate);
        System.out.println("\nRate updated: " + currency + " = " + rate);
        notifyObservers(currency, rate);
    }
}
