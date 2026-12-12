// Lesson 35 — predict before running: count the neighbours of the corner cell [0][0] that hold 1,
// looking up, down, left and right, with no bounds checks. Does it print a count, or crash?

public class PredictCorner {
    public static void main(String[] args) {
        int[][] grid = {
            {0, 1, 0},
            {1, 0, 0},
            {0, 0, 1}
        };
        int r = 0;
        int c = 0;
        int count = 0;
        if (grid[r - 1][c] == 1) {
            count++;
        }
        if (grid[r + 1][c] == 1) {
            count++;
        }
        if (grid[r][c - 1] == 1) {
            count++;
        }
        if (grid[r][c + 1] == 1) {
            count++;
        }
        System.out.println(count);
    }
}
