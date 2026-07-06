package week6and7;

public class CheckSudokuSolution {

    public static void main(String[] args) {

        int[][] grid = {
                {5,3,4,6,7,8,9,1,2},
                {6,7,2,1,9,5,3,4,8},
                {1,9,8,3,4,2,5,6,7},
                {8,5,9,7,6,1,4,2,3},
                {4,2,6,8,5,3,7,9,1},
                {7,1,3,9,2,4,8,5,6},
                {9,6,1,5,3,7,2,8,4},
                {2,8,7,4,1,9,6,3,5},
                {3,4,5,2,8,6,1,7,9}
        };

        if (isValid(grid)) {
            System.out.println("Valid Sudoku Solution");
        } else {
            System.out.println("Invalid Sudoku Solution");
        }
    }

    public static boolean isValid(int[][] grid) {

        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[10];
            boolean[] col = new boolean[10];

            for (int j = 0; j < 9; j++) {

                if (row[grid[i][j]])
                    return false;
                row[grid[i][j]] = true;

                if (col[grid[j][i]])
                    return false;
                col[grid[j][i]] = true;
            }
        }

        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
            for (int boxCol = 0; boxCol < 9; boxCol += 3) {

                boolean[] box = new boolean[10];

                for (int r = boxRow; r < boxRow + 3; r++) {
                    for (int c = boxCol; c < boxCol + 3; c++) {

                        if (box[grid[r][c]])
                            return false;

                        box[grid[r][c]] = true;
                    }
                }
            }
        }

        return true;
    }
}