// Lesson 34 — predict before running: the outer loop is the column, the inner loop the row.
// Write down the nine numbers in the order this prints them.

public class PredictColumnMajor {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int c = 0; c < grid[0].length; c++) {
            for (int r = 0; r < grid.length; r++) {
                System.out.print(grid[r][c] + " ");
            }
        }
        System.out.println();
    }
}
