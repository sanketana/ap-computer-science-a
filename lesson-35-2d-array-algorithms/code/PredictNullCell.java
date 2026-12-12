// Lesson 35 — predict before running: a 3 x 3 board of Strings with one "X" placed.
// Write down what this prints before you run it.

public class PredictNullCell {
    public static void main(String[] args) {
        String[][] board = new String[3][3];
        board[1][1] = "X";
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c].equals("X")) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
