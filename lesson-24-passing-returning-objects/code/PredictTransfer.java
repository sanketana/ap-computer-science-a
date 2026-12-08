// Lesson 24 — Predict the Output
// Two methods are given a Wallet. One changes the wallet; one only changes its own variable.
// Write down all three lines BEFORE running it.
// The lines to look at: from.take(amount);   and   w = new Wallet(100);

public class PredictTransfer {
    public static void pay(Wallet from, Wallet to, int amount) {
        from.take(amount);
        to.add(amount);
    }

    public static void replace(Wallet w) {
        w = new Wallet(100);
    }

    public static void main(String[] args) {
        Wallet mine = new Wallet(50);
        Wallet yours = new Wallet(20);

        pay(mine, yours, 15);
        System.out.println(mine.getCash() + " " + yours.getCash());

        replace(mine);
        System.out.println(mine.getCash());

        replace(yours);
        yours.add(1);
        System.out.println(yours.getCash());
    }
}
