package Prac6;

public class MobileAppObserver implements IObserver {

    @Override
    public void update(String currency, double rate) {
        System.out.println("Mobile App Alert! New " + currency + " rate: " + rate);
    }
}
