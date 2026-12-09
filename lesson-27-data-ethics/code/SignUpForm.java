// Lesson 27 — A sign-up form that collects everything
// A school wants to know one thing: does screen time go with less sleep, in grades 9 to 12?
// This form was written first and asks for far more. Run it, then decide, field by field,
// which ones the question actually needs.

public class SignUpForm {
    private String fullName;
    private String dateOfBirth;
    private String phone;
    private String homeAddress;
    private int grade;
    private String travel;
    private double sleepHours;
    private double screenHours;
    private boolean seesCounsellor;

    public SignUpForm(String fullName, String dateOfBirth, String phone, String homeAddress,
                      int grade, String travel, double sleepHours, double screenHours,
                      boolean seesCounsellor) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.homeAddress = homeAddress;
        this.grade = grade;
        this.travel = travel;
        this.sleepHours = sleepHours;
        this.screenHours = screenHours;
        this.seesCounsellor = seesCounsellor;
    }

    public String toString() {
        return fullName + ", born " + dateOfBirth + ", " + phone + ", " + homeAddress + ", grade " + grade
            + ", travels by " + travel + ", sleeps " + sleepHours + " h, screens " + screenHours
            + " h, sees counsellor: " + seesCounsellor;
    }

    public static void main(String[] args) {
        SignUpForm form = new SignUpForm("Kavya Rao", "14-03-2010", "98450 00000", "12 Lake Road",
                                         11, "cycle", 6.0, 5.5, true);
        System.out.println(form);
    }
}
