// Lesson 23 — Predict the Output
// One method returns a value and one doesn't. Write down both lines BEFORE running it.
// The line to look at: card.addValue(-20);

public class PredictVoid {
    public static void main(String[] args) {
        GiftCard card = new GiftCard("G-3", 40);
        card.addValue(-20);
        card.spend(15);
        card.addValue(5);
        System.out.println(card.spend(31));
        System.out.println(card);
    }
}
