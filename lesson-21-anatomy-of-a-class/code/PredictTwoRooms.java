// Lesson 21 — Predict the Output
// Two objects of the same class. Write down both lines BEFORE running it.
// The line to look at: a.raise(1);

public class PredictTwoRooms {
    public static void main(String[] args) {
        Thermostat a = new Thermostat("kitchen", 19);
        Thermostat b = new Thermostat("bedroom", 19);
        a.raise(2);
        b.raise(-1);
        a.raise(1);
        System.out.println(a.getRoom() + " " + a.getTarget());
        System.out.println(b.getRoom() + " " + b.getTarget());
    }
}
