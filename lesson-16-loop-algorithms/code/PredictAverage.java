// Lesson 16 — Self-check: count, sum, average
// The loop looks at 1 to 6 and keeps the numbers that aren't multiples of 4.
// Write down all four lines, then run it.
// The line to look at: the two averages, sum / count and sum / (double) count.

public class PredictAverage {
    public static void main(String[] args) {
        int sum = 0;
        int count = 0;
        for (int i = 1; i <= 6; i++) {
            if (i % 4 != 0) {
                sum += i;
                count++;
            }
        }
        System.out.println("count: " + count);
        System.out.println("sum: " + sum);
        System.out.println(sum / count);
        System.out.println(sum / (double) count);
    }
}
