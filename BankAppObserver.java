package Prac6;

public class BankAppObserver implements IObserver {

    private String name;

    public BankAppObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.println("Bank App [" + name + "] notification: "
                + currency + " rate changed to " + rate);
    }
}
