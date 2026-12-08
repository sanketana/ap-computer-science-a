// Lesson 21 — The Thermostat class (provided, for the predictions).
// Every Thermostat object has its own room and its own target temperature.
// The fields are private: only code inside this class can use them directly.

public class Thermostat {
    private String room;
    private int target;

    public Thermostat(String roomName, int startTarget) {
        room = roomName;
        target = startTarget;
    }

    public String getRoom() {
        return room;
    }

    public int getTarget() {
        return target;
    }

    public void raise(int degrees) {
        target = target + degrees;
    }

    public static void main(String[] args) {
        Thermostat t = new Thermostat("hall", 20);
        t.raise(2);
        System.out.println(t.getRoom() + " " + t.getTarget());
    }
}
