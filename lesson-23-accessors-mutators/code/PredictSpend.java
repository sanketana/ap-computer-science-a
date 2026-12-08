// Lesson 23 — Predict the Output
// Write down all three lines BEFORE running it.
// The line to look at: boolean second = card.spend(30);

public class PredictSpend {
    public static void main(String[] args) {
        GiftCard card = new GiftCard("G-7", 50);
        boolean first = card.spend(30);
        boolean second = card.spend(30);
        card.spend(-5);
        System.out.println(first + " " + second);
        System.out.println(card.getBalance());
        System.out.println(card);
    }
}
