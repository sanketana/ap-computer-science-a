// Lesson 24 — The Wallet class (provided, for the predictions).

public class Wallet {
    private int cash;

    public Wallet(int cash) {
        this.cash = cash;
    }

    public int getCash() {
        return cash;
    }

    public void add(int amount) {
        cash = cash + amount;
    }

    public void take(int amount) {
        cash = cash - amount;
    }

    public static void main(String[] args) {
        Wallet w = new Wallet(10);
        w.add(5);
        System.out.println(w.getCash());
    }
}
