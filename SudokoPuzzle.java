package tasks;
import java.util.Scanner;

public class SudokoPuzzle{

    static final int SIZE = 9;

    // Function to print the Sudoku grid
    static void printGrid(int[][] grid) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Check if a number can be placed
    static boolean isSafe(int[][] grid, int row, int col, int num) {

        // Check row
        for (int x = 0; x < SIZE; x++) {
            if (grid[row][x] == num)
                return false;
        }

        // Check column
        for (int x = 0; x < SIZE; x++) {
            if (grid[x][col] == num)
                return false;
        }

        // Check 3x3 box
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (grid[i][j] == num)
                    return false;
            }
        }

        return true;
    }

    // Backtracking function
    static boolean solveSudoku(int[][] grid) {

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                if (grid[row][col] == 0) {

                    for (int num = 1; num <= 9; num++) {

                        if (isSafe(grid, row, col, num)) {

                            grid[row][col] = num;

                            if (solveSudoku(grid))
                                return true;

                            // Backtrack
                            grid[row][col] = 0;
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[9][9];

        System.out.println("Enter the Sudoku Grid (Use 0 for empty cells):");

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        if (solveSudoku(grid)) {
            System.out.println("\nSolved Sudoku:");
            printGrid(grid);
        } else {
            System.out.println("No solution exists.");
        }

        sc.close();
    }
}
