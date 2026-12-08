// Lesson 23 — The GiftCard class (provided, for the predictions).
// There is no setBalance. The only ways to change the balance are spend and addValue,
// and both check the amount first.

public class GiftCard {
    private String code;
    private int balance;

    public GiftCard(String code, int balance) {
        this.code = code;
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    /** Takes amount off the card if it can. Returns true if it did, false if it refused. */
    public boolean spend(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    /** Adds amount to the card. A zero or negative amount is ignored. */
    public void addValue(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public String toString() {
        return "Card " + code + ": " + balance;
    }

    public static void main(String[] args) {
        GiftCard g = new GiftCard("G-1", 10);
        System.out.println(g.spend(4) + " " + g);
    }
}
