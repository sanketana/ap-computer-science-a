// Lesson 22 — The Settings class (provided, for the self-check).
// It has four fields and no constructor at all. Java gives it one anyway.

public class Settings {
    private int volume;
    private double brightness;
    private boolean muted;
    private String theme;

    public int getVolume() {
        return volume;
    }

    public double getBrightness() {
        return brightness;
    }

    public boolean isMuted() {
        return muted;
    }

    public String getTheme() {
        return theme;
    }

    public static void main(String[] args) {
        Settings s = new Settings();
        System.out.println(s.getVolume());
    }
}
