import java.util.*;

public class SudokuGenerator {

    private static final int SIZE = 9;
    private static final int EMPTY = 0;
    private int[][] grid = new int[SIZE][SIZE];
    private Random random = new Random();

    public int[][] generate() {
        fillGrid(0, 0);
        return grid;
    }

    private boolean fillGrid(int row, int col) {
        if (row == SIZE) return true;

        int nextRow = (col == SIZE - 1) ? row + 1 : row;
        int nextCol = (col + 1) % SIZE;

        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) numbers.add(i);
        Collections.shuffle(numbers);

        for (int num : numbers) {
            if (isValid(row, col, num)) {
                grid[row][col] = num;
                if (fillGrid(nextRow, nextCol)) return true;
                grid[row][col] = EMPTY;
            }
        }
        return false;
    }

    private boolean isValid(int row, int col, int num) {
        for (int i = 0; i < SIZE; i++) {
            if (grid[row][i] == num || grid[i][col] == num) return false;
        }

        int boxRow = row / 3 * 3;
        int boxCol = col / 3 * 3;
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if (grid[r][c] == num) return false;
            }
        }
        return true;
    }
    public static void removeNumbers(int[][] grid, int clues) {
        Random rand = new Random();
        int removed = 81 - clues;

        while (removed > 0) {
            int r = rand.nextInt(9);
            int c = rand.nextInt(9);
            if (grid[r][c] != 0) {
                grid[r][c] = 0;
                removed--;
            }
        }
    }

}
