// Lesson 22 — Predict the Output
// Settings has no constructor and never gives its fields a value. Write down all four
// lines BEFORE running it.
// The line to look at: new Settings()

public class PredictDefaults {
    public static void main(String[] args) {
        Settings s = new Settings();
        System.out.println(s.getVolume());
        System.out.println(s.getBrightness());
        System.out.println(s.isMuted());
        System.out.println(s.getTheme());
    }
}
