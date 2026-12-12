// Lesson 34 — predict before running: a 2-row, 3-column grid, with the two loop bounds swapped.
// Write down everything this prints, and where it stops, before you run it.

public class PredictBounds2D {
    public static void main(String[] args) {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6}
        };
        for (int r = 0; r < grid[0].length; r++) {
            for (int c = 0; c < grid.length; c++) {
                System.out.print(grid[r][c] + " ");
            }
        }
        System.out.println();
    }
}
